package com.example.learninglanguages.domain.usecases

import com.example.learninglanguages.domain.model.CommunityMember
import com.example.learninglanguages.data.repository.CommunityRepository
import javax.inject.Inject

class GetCommunityMembersUseCase @Inject constructor(
    private val repository: CommunityRepository
) {
    suspend operator fun invoke(page: Int): Result<List<CommunityMember>> {
        return repository.getCommunityMembers(page)
    }
}
