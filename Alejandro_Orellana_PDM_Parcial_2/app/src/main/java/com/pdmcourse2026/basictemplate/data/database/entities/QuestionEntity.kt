package com.pdmcourse2026.basictemplate.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pdmcourse2026.basictemplate.data.model.Question

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey val id: Int,
    val text: String
)

fun QuestionEntity.toModel(options: List<com.pdmcourse2026.basictemplate.data.model.Option>): Question {
    return Question(
        id = id,
        text = text,
        options = options
    )
}
