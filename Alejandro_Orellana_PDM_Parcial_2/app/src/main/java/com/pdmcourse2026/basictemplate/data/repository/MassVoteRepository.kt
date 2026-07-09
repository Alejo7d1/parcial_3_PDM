package com.pdmcourse2026.basictemplate.data.repository

import com.pdmcourse2026.basictemplate.data.model.Question
import kotlinx.coroutines.flow.Flow

interface MassVoteRepository {
    fun getQuestions(): Flow<List<Question>>
    suspend fun refreshQuestions(): Result<Unit>
    suspend fun submitMassVote(votes: Map<Int, Int>): Result<Unit>
}
