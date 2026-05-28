package com.example.learninglanguages.domain.model

data class CommunityMember(
    val id: Int,
    val firstName: String,
    val topic: String,
    val pictureUrl: String,
    val natives: List<String>,
    val learns: List<String>,
    val referenceCnt: Int,
    val isLiked: Boolean = false
) {
    val isNew: Boolean get() = referenceCnt == 0
}