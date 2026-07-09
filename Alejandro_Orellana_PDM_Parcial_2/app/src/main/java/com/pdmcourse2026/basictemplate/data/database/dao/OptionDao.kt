package com.pdmcourse2026.basictemplate.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Delete
import com.pdmcourse2026.basictemplate.data.database.entities.OptionEntity
import com.pdmcourse2026.basictemplate.data.database.entities.QuestionEntity
import com.pdmcourse2026.basictemplate.data.database.entities.QuestionWithOptions
import kotlinx.coroutines.flow.Flow

@Dao
interface OptionDao {

    @Transaction
    @Query("SELECT * FROM questions")
    fun getQuestionsWithOptions(): Flow<List<QuestionWithOptions>>

    @Query("SELECT * FROM options")
    fun getAllOptions(): Flow<List<OptionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOptions(options: List<OptionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOption(option: OptionEntity)

    @Delete
    suspend fun deleteOption(option: OptionEntity)

    @Transaction
    suspend fun clearAndInsert(questions: List<QuestionEntity>, options: List<OptionEntity>) {
        clearAll()
        insertQuestions(questions)
        insertOptions(options)
    }

    @Query("DELETE FROM questions")
    suspend fun clearQuestions()

    @Query("DELETE FROM options")
    suspend fun clearOptions()

    suspend fun clearAll() {
        clearOptions()
        clearQuestions()
    }
}
