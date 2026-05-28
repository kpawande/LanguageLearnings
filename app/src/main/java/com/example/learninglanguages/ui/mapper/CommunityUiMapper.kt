package com.example.learninglanguages.ui.mapper

import com.example.learninglanguages.domain.model.CommunityMember

data class CommunityMemberUiModel(
    val id: Int,
    val firstName: String,
    val helpText: String,
    val pictureUrl: String,
    val natives: String,
    val learns: String,
    val referenceCnt: Int,
    val isLiked: Boolean,
    val isNew: Boolean
)

fun CommunityMember.toUiModel(): CommunityMemberUiModel {
    return CommunityMemberUiModel(
        id = id,
        firstName = firstName,
        helpText = natives.toHelpText() ?: topic,
        pictureUrl = pictureUrl,
        natives = natives.joinToString(" ").uppercase(),
        learns = learns.joinToString(" ").uppercase(),
        referenceCnt = referenceCnt,
        isLiked = isLiked,
        isNew = isNew
    )
}

private fun List<String>.toHelpText(): String? {
    if (isEmpty()) return null
    val fullLanguageNames = map { LanguageMapper.getLanguageName(it) }
    return when {
        fullLanguageNames.isEmpty() -> null
        fullLanguageNames.size == 1 -> fullLanguageNames[0]
        else -> fullLanguageNames.dropLast(1).joinToString(", ") + " and " + fullLanguageNames.last()
    }
}
