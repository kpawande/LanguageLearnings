package com.example.learninglanguages.domain.usecases

import com.example.learninglanguages.data.repository.CommunityRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import javax.inject.Inject

class ObserveLikedMembersUseCase @Inject constructor(
    private val repository: CommunityRepository
) {
    operator fun invoke(): Flow<Set<String>> {
        return repository.getLikedMemberIds().distinctUntilChanged()
    }
}
