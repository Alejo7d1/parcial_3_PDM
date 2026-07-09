package com.pdmcourse2026.basictemplate.data.repository

import com.pdmcourse2026.basictemplate.data.model.Vote
import kotlinx.coroutines.flow.Flow

interface VoteRepository {
    fun getVotesLocal(): Flow<List<Vote>>
    suspend fun refreshVotes()
    suspend fun vote(id: Int): Result<Unit>
}
