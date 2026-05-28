package com.example.learninglanguages.data.network

import com.example.learninglanguages.data.network.model.CommunityMemberDto
import javax.inject.Inject

interface CommunityDataSource {
    suspend fun getCommunityMembers(page: Int): List<CommunityMemberDto>
}

class CommunityDataSourceImpl @Inject constructor(
    private val communityApi: CommunityApi
): CommunityDataSource{
    override suspend fun getCommunityMembers(page: Int): List<CommunityMemberDto> {
        val response = communityApi.getCommunityMembers(page)
        return response.members
    }
}