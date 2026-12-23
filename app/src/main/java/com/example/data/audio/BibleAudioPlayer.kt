package com.example.data.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

data class AudioQueueItem(
    val id: String,
    val label: String,
    val verseNumber: Int?,
    val text: String
)

data class AudioPlaybackState(
    val isEngineReady: Boolean = false,
    val isPlaying: Boolean = false,
    val currentTitle: String = "",
    val currentVerseNumber: Int? = null,
    val currentIndex: Int = 0,
    val totalItems: Int = 0,
    val speechRate: Float = 1.0f,
    val errorMessage: String? = null
)

class BibleAudioPlayer(context: Context) {
    private var tts: TextToSpeech? = null
    private var queue: List<AudioQueueItem> = emptyList()
    private var activeIndex: Int = 0
    private var currentLocale: Locale = Locale.Builder().setLanguage("pt").setRegion("BR").build()

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                configureLocale(currentLocale)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _state.update { it.copy(isPlaying = true, errorMessage = null) }
                    }

                    override fun onDone(utteranceId: String?) {
                        if (activeIndex + 1 < queue.size) {
                            activeIndex += 1
                            speakCurrentItem()
                        } else {
                            _state.update {
                                it.copy(
                                    isPlaying = false,
                                    currentVerseNumber = null
                                )
                            }
                        }
                    }

                    @Deprecated("Deprecated in API 21")
                    override fun onError(utteranceId: String?) {
                        _state.update {
                            it.copy(
                                isPlaying = false,
                                errorMessage = "Não foi possível reproduzir o áudio neste dispositivo."
                            )
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _state.update {
                            it.copy(
                                isPlaying = false,
                                errorMessage = "Falha na síntese de voz offline (código $errorCode)."
                            )
                        }
                    }
                })
                _state.update { it.copy(isEngineReady = true) }
            } else {
                _state.update {
                    it.copy(
                        isEngineReady = false,
                        errorMessage = "Motor de voz offline indisponível neste dispositivo."
                    )
                }
            }
        }
    }

    private fun configureLocale(locale: Locale) {
        val result = tts?.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts?.setLanguage(Locale.getDefault())
        }
    }

    fun setLanguageTag(languageTag: String) {
        val locale = Locale.forLanguageTag(languageTag)
        currentLocale = locale
        if (_state.value.isEngineReady) {
            configureLocale(locale)
        }
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.75f, 1.5f)
        tts?.setSpeechRate(clamped)
        _state.update { it.copy(speechRate = clamped) }
    }

    fun playSingle(title: String, text: String, verseNumber: Int? = null) {
        playQueue(
            title = title,
            items = listOf(AudioQueueItem("single", title, verseNumber, text)),
            startIndex = 0
        )
    }

    fun playQueue(title: String, items: List<AudioQueueItem>, startIndex: Int = 0) {
        if (items.isEmpty()) return
        queue = items
        activeIndex = startIndex.coerceIn(0, items.lastIndex)
        _state.update {
            it.copy(
                currentTitle = title,
                totalItems = items.size,
                currentIndex = activeIndex,
                errorMessage = null
            )
        }
        speakCurrentItem()
    }

    private fun speakCurrentItem() {
        val engine = tts ?: return
        val item = queue.getOrNull(activeIndex) ?: return
        engine.setSpeechRate(_state.value.speechRate)
        _state.update {
            it.copy(
                isPlaying = true,
                currentIndex = activeIndex,
                currentVerseNumber = item.verseNumber
            )
        }
        engine.speak(item.text, TextToSpeech.QUEUE_FLUSH, null, item.id)
    }

    fun skipNext() {
        if (queue.isEmpty()) return
        if (activeIndex + 1 < queue.size) {
            activeIndex += 1
            speakCurrentItem()
        }
    }

    fun skipPrevious() {
        if (queue.isEmpty()) return
        if (activeIndex > 0) {
            activeIndex -= 1
            speakCurrentItem()
        }
    }

    fun togglePlayPause() {
        if (_state.value.isPlaying) {
            tts?.stop()
            _state.update { it.copy(isPlaying = false) }
        } else if (queue.isNotEmpty()) {
            speakCurrentItem()
        }
    }

    fun stop() {
        tts?.stop()
        queue = emptyList()
        activeIndex = 0
        _state.update {
            it.copy(
                isPlaying = false,
                currentTitle = "",
                currentVerseNumber = null,
                currentIndex = 0,
                totalItems = 0,
                errorMessage = null
            )
        }
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
