package com.example.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.PastelThemeId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar
import java.util.concurrent.TimeUnit

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "a_melhor_biblia_prefs")

internal fun currentEpochDayApi24(): Long {
    val cal = Calendar.getInstance()
    val localOffsetMs = cal.get(Calendar.ZONE_OFFSET) + cal.get(Calendar.DST_OFFSET)
    return TimeUnit.MILLISECONDS.toDays(cal.timeInMillis + localOffsetMs)
}

data class UserPreferences(
    val themeId: PastelThemeId = PastelThemeId.PERGAMINHO,
    val activeVersionCode: String = "ACF",
    val scriptureFontSizeSp: Float = 18f,
    val ttsSpeed: Float = 1.0f,
    val lastBookIndex: Int = 0,
    val lastChapter: Int = 1,
    val quizCycleNumber: Int = 1,
    val quizCycleStartEpochDay: Long = currentEpochDayApi24()
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_ID = stringPreferencesKey("theme_id")
        val ACTIVE_VERSION = stringPreferencesKey("active_version")
        val FONT_SIZE = floatPreferencesKey("font_size_sp")
        val TTS_SPEED = floatPreferencesKey("tts_speed")
        val LAST_BOOK = intPreferencesKey("last_book_index")
        val LAST_CHAPTER = intPreferencesKey("last_chapter")
        val QUIZ_CYCLE = intPreferencesKey("quiz_cycle_number")
        val QUIZ_START_EPOCH_DAY = longPreferencesKey("quiz_cycle_start_epoch_day")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            themeId = PastelThemeId.fromId(prefs[Keys.THEME_ID]),
            activeVersionCode = prefs[Keys.ACTIVE_VERSION] ?: "ACF",
            scriptureFontSizeSp = prefs[Keys.FONT_SIZE] ?: 18f,
            ttsSpeed = prefs[Keys.TTS_SPEED] ?: 1.0f,
            lastBookIndex = prefs[Keys.LAST_BOOK] ?: 0,
            lastChapter = prefs[Keys.LAST_CHAPTER] ?: 1,
            quizCycleNumber = prefs[Keys.QUIZ_CYCLE] ?: 1,
            quizCycleStartEpochDay = prefs[Keys.QUIZ_START_EPOCH_DAY] ?: currentEpochDayApi24()
        )
    }

    suspend fun setTheme(themeId: PastelThemeId) {
        context.dataStore.edit { it[Keys.THEME_ID] = themeId.id }
    }

    suspend fun setActiveVersion(versionCode: String) {
        context.dataStore.edit { it[Keys.ACTIVE_VERSION] = versionCode }
    }

    suspend fun setFontSize(sizeSp: Float) {
        context.dataStore.edit { it[Keys.FONT_SIZE] = sizeSp.coerceIn(14f, 26f) }
    }

    suspend fun setTtsSpeed(speed: Float) {
        context.dataStore.edit { it[Keys.TTS_SPEED] = speed.coerceIn(0.75f, 1.5f) }
    }

    suspend fun setLastRead(bookIndex: Int, chapter: Int) {
        context.dataStore.edit {
            it[Keys.LAST_BOOK] = bookIndex
            it[Keys.LAST_CHAPTER] = chapter
        }
    }

    suspend fun ensureQuizStartEpochDay() {
        context.dataStore.edit { prefs ->
            if (prefs[Keys.QUIZ_START_EPOCH_DAY] == null) {
                prefs[Keys.QUIZ_START_EPOCH_DAY] = currentEpochDayApi24()
            }
        }
    }

    suspend fun startNewQuizCycle(nextCycle: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.QUIZ_CYCLE] = nextCycle
            prefs[Keys.QUIZ_START_EPOCH_DAY] = currentEpochDayApi24()
        }
    }
}
