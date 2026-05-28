package com.example.learninglanguages.domain.usecases

import com.example.learninglanguages.data.repository.CommunityRepository
import javax.inject.Inject

class ToggleLikeUseCase @Inject constructor(
    private val repository: CommunityRepository
) {
    suspend operator fun invoke(memberId: Int) {
        repository.toggleLike(memberId)
    }
}