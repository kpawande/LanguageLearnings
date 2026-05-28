package com.example.learninglanguages.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learninglanguages.domain.model.CommunityMember
import com.example.learninglanguages.domain.usecases.GetCommunityMembersUseCase
import com.example.learninglanguages.domain.usecases.ObserveLikedMembersUseCase
import com.example.learninglanguages.domain.usecases.ToggleLikeUseCase
import com.example.learninglanguages.ui.mapper.CommunityMemberUiModel
import com.example.learninglanguages.ui.mapper.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface CommunityUiState {
    object Loading : CommunityUiState
    data class Success(
        val members: List<CommunityMemberUiModel>,
        val isPaginationLoading: Boolean = false,
        val endOfPaginationReached: Boolean = false
    ) : CommunityUiState

    data class Error(val message: String) : CommunityUiState
}

@HiltViewModel
class CommunityViewModel @Inject constructor(
    private val getCommunityMembersUseCase: GetCommunityMembersUseCase,
    private val observeLikedMembersUseCase: ObserveLikedMembersUseCase,
    private val toggleLikeUseCase: ToggleLikeUseCase,
) : ViewModel() {

    private val _paginationState = MutableStateFlow(PaginationState())

    val uiState: StateFlow<CommunityUiState> = combine(
        _paginationState,
        observeLikedMembersUseCase()
    ) { state, likedIds ->
        val uiModels = state.members.map { member ->
            member.copy(isLiked = likedIds.contains(member.id.toString())).toUiModel()
        }

        when {
            state.error != null && state.members.isEmpty() -> CommunityUiState.Error(state.error)
            state.isInitialLoading -> CommunityUiState.Loading
            else -> CommunityUiState.Success(
                members = uiModels,
                isPaginationLoading = state.isPaginationLoading,
                endOfPaginationReached = state.endOfPaginationReached
            )
        }
    }.onStart {
        // Trigger initial load if the list is empty
        if (_paginationState.value.members.isEmpty()) {
            loadNextPage()
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        CommunityUiState.Loading
    )

    fun loadNextPage() {
        val current = _paginationState.value
        if (current.isPaginationLoading || current.endOfPaginationReached) return

        viewModelScope.launch {
            _paginationState.update { it.copy(isPaginationLoading = true, error = null) }

            getCommunityMembersUseCase(current.currentPage).onSuccess { newMembers ->
                _paginationState.update {
                    it.copy(
                        members = it.members + newMembers,
                        currentPage = it.currentPage + 1,
                        isPaginationLoading = false,
                        endOfPaginationReached = newMembers.isEmpty() || newMembers.size < 20
                    )
                }
            }.onFailure { e ->
                _paginationState.update {
                    it.copy(isPaginationLoading = false, error = e.message ?: "Unknown error")
                }
            }
        }
    }

    fun toggleLike(memberId: Int) {
        viewModelScope.launch {
            toggleLikeUseCase(memberId)
        }
    }

    private data class PaginationState(
        val members: List<CommunityMember> = emptyList(),
        val currentPage: Int = 1,
        val isPaginationLoading: Boolean = false,
        val endOfPaginationReached: Boolean = false,
        val error: String? = null
    ) {
        val isInitialLoading: Boolean get() = isPaginationLoading && members.isEmpty()
    }
}