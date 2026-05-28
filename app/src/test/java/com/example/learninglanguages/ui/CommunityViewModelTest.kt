package com.example.learninglanguages.ui

import app.cash.turbine.test
import com.example.learninglanguages.domain.model.CommunityMember
import com.example.learninglanguages.domain.usecases.GetCommunityMembersUseCase
import com.example.learninglanguages.domain.usecases.ObserveLikedMembersUseCase
import com.example.learninglanguages.domain.usecases.ToggleLikeUseCase
import com.example.learninglanguages.rules.CoroutinesDispatcherTestRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import kotlinx.coroutines.yield
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommunityViewModelTest {

    @get:Rule
    val coroutineRule = CoroutinesDispatcherTestRule()

    private val getCommunityMembersUseCase = mockk<GetCommunityMembersUseCase>()
    private val observeLikedMembersUseCase = mockk<ObserveLikedMembersUseCase>()
    private val toggleLikeUseCase = mockk<ToggleLikeUseCase>()

    private lateinit var viewModel: CommunityViewModel

    @Before
    fun setup() {
        every { observeLikedMembersUseCase() } returns flowOf(emptySet())
    }

    @Test
    fun `initial load success`() = runTest {
        val members = listOf(
            CommunityMember(1, "John", "Topic", "url", listOf("en"), listOf("de"), 0)
        )
        coEvery { getCommunityMembersUseCase(1) } returns Result.success(members)

        viewModel = CommunityViewModel(getCommunityMembersUseCase, observeLikedMembersUseCase, toggleLikeUseCase)

        viewModel.uiState.test {
            // 1. Initial StateFlow value is Loading
            assertEquals(CommunityUiState.Loading, awaitItem())

            // 2. Success state after initial load triggered by onStart
            val successState = awaitItem() as CommunityUiState.Success
            assertEquals(1, successState.members.size)
            assertEquals("John", successState.members[0].firstName)
            assertTrue(successState.members[0].isNew)
        }
    }

    @Test
    fun `initial load failure shows error`() = runTest {
        coEvery { getCommunityMembersUseCase(1) } returns Result.failure(Exception("Unknown Error"))

        viewModel = CommunityViewModel(getCommunityMembersUseCase, observeLikedMembersUseCase, toggleLikeUseCase)

        viewModel.uiState.test {
            assertEquals(CommunityUiState.Loading, awaitItem())
            val errorState = awaitItem() as CommunityUiState.Error
            assertEquals("Unknown Error", errorState.message)
        }
    }

    @Test
    fun `toggle like calls use case`() = runTest {
        coEvery { getCommunityMembersUseCase(1) } returns Result.success(emptyList())
        coEvery { toggleLikeUseCase(1) } returns Unit

        viewModel = CommunityViewModel(getCommunityMembersUseCase, observeLikedMembersUseCase, toggleLikeUseCase)

        viewModel.toggleLike(1)
        advanceUntilIdle()

        coVerify { toggleLikeUseCase(1) }
    }

    @Test
    fun `pagination loads next page`() = runTest {
        val page1 = List(20) { CommunityMember(it, "User $it", "Topic", "url", listOf("en"), listOf("de"), 10) }
        val page2 = listOf(CommunityMember(20, "User 20", "Topic", "url", listOf("en"), listOf("de"), 10))

        coEvery { getCommunityMembersUseCase(1) } returns Result.success(page1)
        coEvery { getCommunityMembersUseCase(2) } coAnswers {
            yield()
            Result.success(page2)
        }

        viewModel = CommunityViewModel(getCommunityMembersUseCase, observeLikedMembersUseCase, toggleLikeUseCase)

        viewModel.uiState.test {
            awaitItem() // Loading
            val firstPageSuccess = awaitItem() as CommunityUiState.Success
            assertEquals(20, firstPageSuccess.members.size)

            // Trigger next page
            viewModel.loadNextPage()

            // 3. Next item should be Success with isPaginationLoading = true
            val loadingMoreState = awaitItem() as CommunityUiState.Success
            assertTrue(loadingMoreState.isPaginationLoading)
            assertEquals(20, loadingMoreState.members.size) // Previous items still present

            // 4. Finally Page 2 arrives
            val secondPageSuccess = awaitItem() as CommunityUiState.Success
            assertEquals(21, secondPageSuccess.members.size)
            assertTrue(secondPageSuccess.endOfPaginationReached)
        }
    }
}