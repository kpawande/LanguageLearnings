package com.example.learninglanguages.data.network.model

import com.google.gson.annotations.SerializedName

data class CommunityResponse(
    @SerializedName("response")
    val members: List<CommunityMemberDto>,
    @SerializedName("errorCode")
    val errorCode: String?,
    @SerializedName("type")
    val type: String
)

data class CommunityMemberDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("topic")
    val topic: String,
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("pictureUrl")
    val pictureUrl: String,
    @SerializedName("natives")
    val natives: List<String>,
    @SerializedName("learns")
    val learns: List<String>,
    @SerializedName("referenceCnt")
    val referenceCnt: Int
)
