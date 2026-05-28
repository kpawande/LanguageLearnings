package com.example.learninglanguages.data

import com.example.learninglanguages.data.datastore.LikedMembersDataStore
import com.example.learninglanguages.data.network.CommunityApi
import com.example.learninglanguages.data.network.CommunityDataSource
import com.example.learninglanguages.data.network.model.CommunityMemberDto
import com.example.learninglanguages.data.network.model.CommunityResponse
import com.example.learninglanguages.data.repository.CommunityRepositoryImpl
import com.example.learninglanguages.data.repository.CommunityRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CommunityRepositoryImplTest {

    private val dataSource = mockk<CommunityDataSource>()
    private val dataStore = mockk<LikedMembersDataStore>()
    private lateinit var repository: CommunityRepository

    @Before
    fun setup() {
        repository = CommunityRepositoryImpl(dataSource, dataStore)
    }

    @Test
    fun `getCommunityMembers maps dto to domain correctly`() = runTest {
        val dto = CommunityMemberDto(
            id = 1,
            firstName = "Tobi",
            topic = "Topic",
            pictureUrl = "url",
            natives = listOf("de"),
            learns = listOf("en"),
            referenceCnt = 5
        )
        val response = CommunityResponse(listOf(dto), null, "success")
        coEvery { dataSource.getCommunityMembers(1) } returns response.members

        val result = repository.getCommunityMembers(1)

        assertTrue(result.isSuccess)
        val members = result.getOrThrow()
        assertEquals(1, members.size)
        val member = members[0]
        assertEquals(1, member.id)
        assertEquals("Tobi", member.firstName)
        assertEquals(5, member.referenceCnt)
        assertEquals(listOf("de"), member.natives)
    }

    @Test
    fun `getCommunityMembers returns failure on error`() = runTest {
        coEvery { dataSource.getCommunityMembers(1) } throws Exception("Network error")

        val result = repository.getCommunityMembers(1)

        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }
}
