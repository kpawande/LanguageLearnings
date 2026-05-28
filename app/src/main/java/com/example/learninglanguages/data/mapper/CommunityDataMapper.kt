package com.example.learninglanguages.data.mapper

import com.example.learninglanguages.data.network.model.CommunityMemberDto
import com.example.learninglanguages.domain.model.CommunityMember

fun CommunityMemberDto.toCommunityMember(): CommunityMember =
    CommunityMember(
        id = id,
        firstName = firstName,
        topic = topic,
        pictureUrl = pictureUrl,
        natives = natives,
        learns = learns,
        referenceCnt = referenceCnt
    )
