package com.pdmcourse2026.basictemplate.data.repository

import com.pdmcourse2026.basictemplate.data.api.VoteAPI
import com.pdmcourse2026.basictemplate.data.database.dao.OptionDao
import com.pdmcourse2026.basictemplate.data.database.entities.OptionEntity
import com.pdmcourse2026.basictemplate.data.database.entities.QuestionEntity
import com.pdmcourse2026.basictemplate.data.database.entities.toModel
import com.pdmcourse2026.basictemplate.data.dto.MassVoteRequest
import com.pdmcourse2026.basictemplate.data.dto.VoteItemDTO
import com.pdmcourse2026.basictemplate.data.model.Question
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MassVoteRepositoryImpl(
    private val api: VoteAPI,
    private val dao: OptionDao
) : MassVoteRepository {

    override fun getQuestions(): Flow<List<Question>> {
        return dao.getQuestionsWithOptions().map { list ->
            list.map { it.toModel() }
        }
    }

    override suspend fun refreshQuestions(): Result<Unit> {
        return try {
            val questionsDto = api.getQuestions()
            val questions = questionsDto.map { QuestionEntity(it.id, it.text) }
            val options = questionsDto.flatMap { q ->
                q.options.map { o -> OptionEntity(o.id, q.id, o.value, o.votes) }
            }
            dao.clearAndInsert(questions, options)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun submitMassVote(votes: Map<Int, Int>): Result<Unit> {
        return try {
            val voteItems = votes.map { (qId, oId) -> VoteItemDTO(qId, oId) }
            val request = MassVoteRequest(voteItems)
            val response = api.postMassVote(request)
            if (response.isSuccess) {
                refreshQuestions()
                Result.success(Unit)
            } else {
                Result.failure(response.exceptionOrNull() ?: Exception("Unknown error"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
