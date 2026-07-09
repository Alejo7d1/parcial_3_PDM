package com.pdmcourse2026.basictemplate.data.api

import com.pdmcourse2026.basictemplate.data.dto.MassVoteRequest
import com.pdmcourse2026.basictemplate.data.dto.MassVoteResponse
import com.pdmcourse2026.basictemplate.data.dto.QuestionDTO
import com.pdmcourse2026.basictemplate.data.model.Vote

interface VoteAPI {
    suspend fun getQuestions(): List<QuestionDTO>
    suspend fun postMassVote(request: MassVoteRequest): Result<MassVoteResponse>
    suspend fun getVotes(): List<Vote>
    suspend fun postVote(id: Int): Result<Unit>
}
