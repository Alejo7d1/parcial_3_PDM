package com.pdmcourse2026.basictemplate.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class QuestionDTO(
    val id: Int,
    val text: String,
    val options: List<OptionDTO>
)

@Serializable
data class OptionDTO(
    val id: Int,
    val value: String,
    val votes: Int
)

@Serializable
data class MassVoteRequest(
    val votes: List<VoteItemDTO>
)

@Serializable
data class VoteItemDTO(
    val questionId: Int,
    val optionId: Int
)

@Serializable
data class MassVoteResponse(
    val updated: List<UpdatedOptionDTO>
)

@Serializable
data class UpdatedOptionDTO(
    val id: Int,
    val questionId: Int,
    val votes: Int
)
