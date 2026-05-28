package com.example.learninglanguages.data.network

import com.example.learninglanguages.data.network.model.CommunityResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommunityApi {
    @GET("api/community_{page}.json")
    suspend fun getCommunityMembers(
        @Path("page") page: Int
    ): CommunityResponse

    companion object {
        const val BASE_URL = "https://tandem2019.web.app/"
    }
}