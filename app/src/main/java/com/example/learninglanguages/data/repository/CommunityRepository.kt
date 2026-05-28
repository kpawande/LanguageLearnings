package com.example.learninglanguages.data.repository

import com.example.learninglanguages.domain.model.CommunityMember
import kotlinx.coroutines.flow.Flow

interface CommunityRepository {
    suspend fun getCommunityMembers(page: Int): Result<List<CommunityMember>>
    fun getLikedMemberIds(): Flow<Set<String>>
    suspend fun toggleLike(memberId: Int)
}