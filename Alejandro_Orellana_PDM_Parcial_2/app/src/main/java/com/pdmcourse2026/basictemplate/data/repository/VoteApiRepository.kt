package com.pdmcourse2026.basictemplate.data.repository

import android.util.Log
import com.pdmcourse2026.basictemplate.data.api.VoteAPI
import com.pdmcourse2026.basictemplate.data.dto.MassVoteRequest
import com.pdmcourse2026.basictemplate.data.dto.MassVoteResponse
import com.pdmcourse2026.basictemplate.data.dto.QuestionDTO
import com.pdmcourse2026.basictemplate.data.model.Vote
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class VoteApiRepository(private val httpClient: HttpClient) : VoteAPI {
    override suspend fun getQuestions(): List<QuestionDTO> {
        return try {
            httpClient.get("parcialtres/questions").body()
        } catch (e: Exception) {
            Log.e("VoteApiRepository", "Error fetching questions: ${e.message}")
            throw e
        }
    }

    override suspend fun postMassVote(request: MassVoteRequest): Result<MassVoteResponse> {
        return try {
            val response: MassVoteResponse = httpClient.post("parcialtres/votes") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
            Result.success(response)
        } catch (e: Exception) {
            Log.e("VoteApiRepository", "Error posting mass vote: ${e.message}")
            Result.failure(e)
        }
    }

    override suspend fun getVotes(): List<Vote> {
        return try {
            httpClient.get("parcialdos/characters").body()
        } catch (e: Exception) {
            Log.e("VoteApiRepository", "Error fetching votes: ${e.message}")
            throw e
        }
    }

    override suspend fun postVote(id: Int): Result<Unit> {
        return try {
            httpClient.post("parcialdos/characters/$id/vote")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("VoteApiRepository", "Error posting vote: ${e.message}")
            Result.failure(e)
        }
    }
}
