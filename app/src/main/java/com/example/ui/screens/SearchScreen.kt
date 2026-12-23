package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.bible.BibleSearchSummary
import com.example.data.bible.BibleThemeTopic
import com.example.data.bible.DailyVerseAndPlansData
import com.example.ui.theme.ScriptureSerifFont
import java.text.Normalizer

@Composable
fun SearchScreen(
    query: String,
    activeVersionCode: String,
    isSearching: Boolean,
    summary: BibleSearchSummary?,
    onQueryChange: (String) -> Unit,
    onSubmitSearch: (String) -> Unit,
    onSelectTheme: (BibleThemeTopic) -> Unit,
    onOpenVerseInReader: (Int, Int) -> Unit,
    onOpenVersionsTab: () -> Unit
) {
    val quickTerms = listOf("amor", "paz", "Senhor", "coração", "luz", "fé", "gigantes", "Abadom", "sabedoria", "Espírito")

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Pesquisa Bíblica", style = MaterialTheme.typography.headlineMedium)
            Text(
                text = "Busque termos, palavras, versículos ou temas e veja quantas vezes aparecem na Bíblia ($activeVersionCode).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("Ex.: amor, Salmos 23, gigantes, Abadom...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange(""); onSubmitSearch("") }) {
                            Icon(Icons.Filled.Clear, contentDescription = "Limpar pesquisa")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSubmitSearch(query) }),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input_field")
            )
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { onSubmitSearch(query) },
                enabled = query.isNotBlank() && !isSearching,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_submit_button")
            ) {
                Icon(Icons.Filled.Search, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Pesquisar e Contar Ocorrências")
            }
        }

        // Quick Term Suggestions
        item {
            Text("Palavras populares", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(quickTerms) { term ->
                    AssistChip(
                        onClick = { onSubmitSearch(term) },
                        label = { Text(term) }
                    )
                }
            }
        }

        // Thematic Search Chips
        item {
            Text("Pesquisar por Temas", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(DailyVerseAndPlansData.themeTopics, key = { it.id }) { topic ->
                    Card(
                        onClick = { onSelectTheme(topic) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)),
                        modifier = Modifier.width(190.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(topic.title, style = MaterialTheme.typography.titleSmall)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                topic.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }

        if (isSearching) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(26.dp))
                    Spacer(Modifier.width(12.dp))
                    Text("Contando ocorrências offline...")
                }
            }
        }

        if (summary != null && !isSearching) {
            // Exact Occurrence Counter Hero Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_occurrence_counter_card")
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Resultado para “${summary.query}” (${summary.versionCode})",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${summary.totalOccurrences}",
                                fontFamily = ScriptureSerifFont,
                                fontSize = 42.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = if (summary.totalOccurrences == 1) "vez na Bíblia\n(em ${summary.matchingVersesCount} versículo)"
                                else "vezes na Bíblia\n(em ${summary.matchingVersesCount} versículos)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest
                            ) {
                                Text(
                                    "Antigo Testamento: ${summary.oldTestamentOccurrences}",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest
                            ) {
                                Text(
                                    "Novo Testamento: ${summary.newTestamentOccurrences}",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        if (summary.topBooks.isNotEmpty()) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "Livros onde mais aparece:",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(summary.topBooks) { bCount ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.85f)
                                    ) {
                                        Text(
                                            "${bCount.bookName} (${bCount.occurrences}×)",
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }

                        if (!summary.isFullTextInstalled) {
                            Spacer(Modifier.height(12.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Filled.CloudDownload,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    "Contagem no pacote offline essencial. Baixe a tradução completa para contar nos 31.102 versículos.",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(onClick = onOpenVersionsTab) {
                                    Text("Baixar")
                                }
                            }
                        }
                    }
                }
            }

            if (summary.matches.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("Nenhuma ocorrência encontrada", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Tente outra palavra-chave ou baixe a tradução completa na aba Versões para pesquisar todos os 31.102 versículos.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(summary.matches, key = { "${it.bookIndex}_${it.chapter}_${it.verse}" }) { verse ->
                    Card(
                        onClick = { onOpenVerseInReader(verse.bookIndex, verse.chapter) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${verse.bookName} ${verse.chapter}:${verse.verse}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = highlightMatches(
                                    text = verse.text,
                                    rawTerm = summary.query.removePrefix("Tema: "),
                                    highlightColor = MaterialTheme.colorScheme.primary
                                ),
                                fontFamily = ScriptureSerifFont,
                                fontSize = 16.sp,
                                lineHeight = 24.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun highlightMatches(
    text: String,
    rawTerm: String,
    highlightColor: androidx.compose.ui.graphics.Color
) = buildAnnotatedString {
    val cleanNeedle = normalizeSimple(rawTerm.trim())
    if (cleanNeedle.length < 2) {
        append(text)
        return@buildAnnotatedString
    }
    val normText = normalizeSimple(text)
    if (normText.length != text.length) {
        // Fallback case-insensitive direct match if normalization changed indices
        val lower = text.lowercase()
        val needle = rawTerm.trim().lowercase()
        var start = 0
        while (start < text.length) {
            val idx = lower.indexOf(needle, start)
            if (idx < 0) {
                append(text.substring(start))
                break
            }
            append(text.substring(start, idx))
            withStyle(SpanStyle(color = highlightColor, fontWeight = FontWeight.Bold)) {
                append(text.substring(idx, idx + needle.length))
            }
            start = idx + needle.length
        }
        return@buildAnnotatedString
    }
    var start = 0
    while (start < text.length) {
        val idx = normText.indexOf(cleanNeedle, start)
        if (idx < 0) {
            append(text.substring(start))
            break
        }
        append(text.substring(start, idx))
        withStyle(SpanStyle(color = highlightColor, fontWeight = FontWeight.Bold)) {
            append(text.substring(idx, idx + cleanNeedle.length))
        }
        start = idx + cleanNeedle.length
    }
}

private fun normalizeSimple(s: String): String =
    Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD)
        .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
