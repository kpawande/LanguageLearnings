package com.example.learninglanguages.ui.mapper

object LanguageMapper {
    private val languageMap = mapOf(
        "en" to "English",
        "de" to "German",
        "es" to "Spanish",
        "ru" to "Russian",
        "fr" to "French",
        "it" to "Italian",
        "ja" to "Japanese",
        "ko" to "Korean",
        "pt" to "Portuguese",
        "zh" to "Chinese",
        "ar" to "Arabic",
        "hi" to "Hindi",
        "tr" to "Turkish",
        "nl" to "Dutch",
        "pl" to "Polish",
        "sv" to "Swedish"
    )

    fun getLanguageName(code: String): String {
        return languageMap[code.lowercase()] ?: code.uppercase()
    }
}