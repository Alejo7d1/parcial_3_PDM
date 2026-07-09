package com.pdmcourse2026.basictemplate.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pdmcourse2026.basictemplate.data.database.entities.VoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VoteDao {
    @Query("SELECT * FROM votes ORDER BY votes DESC")
    fun getAllVotes(): Flow<List<VoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVotes(votes: List<VoteEntity>)

    @Query("DELETE FROM votes")
    suspend fun clearVotes()
}
