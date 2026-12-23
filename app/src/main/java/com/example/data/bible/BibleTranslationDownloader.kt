package com.example.data.bible

import com.example.data.local.BibleDao
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import java.io.IOException
import java.util.concurrent.TimeUnit

data class DownloadProgress(
    val versionCode: String,
    val progress: Float,
    val statusText: String
)

class BibleTranslationDownloader(
    private val bibleDao: BibleDao
) {
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    suspend fun downloadVersion(
        version: BibleVersionEntity,
        onProgress: (DownloadProgress) -> Unit
    ): Result<Int> = withContext(Dispatchers.IO) {
        try {
            onProgress(DownloadProgress(version.versionCode, 0.1f, "Conectando ao servidor..."))
            val request = Request.Builder()
                .url(version.downloadUrl)
                .header("Accept", "application/json")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext Result.failure(
                        IOException("Erro HTTP ${response.code} ao baixar ${version.name}")
                    )
                }

                val rawBody = response.body?.string()
                    ?: return@withContext Result.failure(IOException("Resposta vazia do servidor"))

                onProgress(DownloadProgress(version.versionCode, 0.45f, "Processando 66 livros..."))
                // Strip UTF-8 BOM if present
                val cleanJson = rawBody.trimStart('\uFEFF').trim()
                val booksArray = JSONArray(cleanJson)
                val parsedVerses = ArrayList<BibleVerseEntity>(31200)

                val totalBooks = booksArray.length().coerceAtMost(BibleBooksCatalog.books.size)
                for (bookIdx in 0 until totalBooks) {
                    val bookObj = booksArray.getJSONObject(bookIdx)
                    val meta = BibleBooksCatalog.byIndex(bookIdx)
                    val bookDisplayName = if (version.languageTag.startsWith("pt")) {
                        meta.name
                    } else {
                        bookObj.optString("name", meta.name)
                    }
                    val chaptersArray = bookObj.getJSONArray("chapters")
                    for (chapIdx in 0 until chaptersArray.length()) {
                        val versesArray = chaptersArray.getJSONArray(chapIdx)
                        for (vIdx in 0 until versesArray.length()) {
                            val text = versesArray.getString(vIdx).trim()
                            if (text.isNotEmpty()) {
                                parsedVerses.add(
                                    BibleVerseEntity(
                                        versionCode = version.versionCode,
                                        bookIndex = bookIdx,
                                        bookAbbrev = meta.abbrev,
                                        bookName = bookDisplayName,
                                        testament = meta.testament,
                                        chapter = chapIdx + 1,
                                        verse = vIdx + 1,
                                        text = text
                                    )
                                )
                            }
                        }
                    }
                    if (bookIdx % 10 == 0) {
                        val frac = 0.45f + (bookIdx.toFloat() / totalBooks) * 0.35f
                        onProgress(
                            DownloadProgress(
                                version.versionCode,
                                frac,
                                "Lendo ${meta.name} (${bookIdx + 1}/$totalBooks)..."
                            )
                        )
                    }
                }

                onProgress(
                    DownloadProgress(
                        version.versionCode,
                        0.85f,
                        "Salvando ${parsedVerses.size} versículos offline..."
                    )
                )

                bibleDao.replaceVersionVerses(version.versionCode, parsedVerses)
                bibleDao.upsertVersion(
                    version.copy(
                        isDownloaded = true,
                        isFullTextDownloaded = true,
                        verseCount = parsedVerses.size,
                        downloadedAt = System.currentTimeMillis()
                    )
                )

                onProgress(DownloadProgress(version.versionCode, 1.0f, "Disponível 100% offline!"))
                Result.success(parsedVerses.size)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
