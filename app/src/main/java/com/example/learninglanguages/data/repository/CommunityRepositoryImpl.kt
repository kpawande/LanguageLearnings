package com.example.learninglanguages.data.repository

import com.example.learninglanguages.data.datastore.LikedMembersDataStore
import com.example.learninglanguages.data.mapper.toCommunityMember
import com.example.learninglanguages.data.network.CommunityDataSource
import com.example.learninglanguages.domain.model.CommunityMember
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CommunityRepositoryImpl @Inject constructor(
    private val dataSource: CommunityDataSource,
    private val dataStore: LikedMembersDataStore
) : CommunityRepository {

    override suspend fun getCommunityMembers(page: Int): Result<List<CommunityMember>> {
        return try {
            val members = dataSource.getCommunityMembers(page)
            Result.success(members.map { it.toCommunityMember() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getLikedMemberIds(): Flow<Set<String>> {
        return dataStore.likedMemberIds
    }

    override suspend fun toggleLike(memberId: Int) {
        dataStore.toggleLike(memberId)
    }
}