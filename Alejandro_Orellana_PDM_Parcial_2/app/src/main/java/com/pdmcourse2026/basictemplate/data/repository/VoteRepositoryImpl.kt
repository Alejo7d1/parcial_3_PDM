package com.pdmcourse2026.basictemplate.data.repository

import com.pdmcourse2026.basictemplate.data.api.VoteAPI
import com.pdmcourse2026.basictemplate.data.database.dao.VoteDao
import com.pdmcourse2026.basictemplate.data.database.entities.toEntity
import com.pdmcourse2026.basictemplate.data.database.entities.toModel
import com.pdmcourse2026.basictemplate.data.model.Vote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VoteRepositoryImpl(
    private val voteApi: VoteAPI,
    private val voteDao: VoteDao
) : VoteRepository {

    override fun getVotesLocal(): Flow<List<Vote>> {
        return voteDao.getAllVotes().map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun refreshVotes() {
        try {
            val remoteVotes = voteApi.getVotes()
            voteDao.insertVotes(remoteVotes.map { it.toEntity() })
        } catch (e: Exception) {
            throw e
        }
    }

    override suspend fun vote(id: Int): Result<Unit> {
        return try {
            val result = voteApi.postVote(id)
            if (result.isSuccess) {
                refreshVotes()
                Result.success(Unit)
            } else {
                Result.failure(result.exceptionOrNull() ?: Exception("Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
