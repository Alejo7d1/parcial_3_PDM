package com.pdmcourse2026.basictemplate.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.pdmcourse2026.basictemplate.data.model.Option

@Entity(
    tableName = "options",
    foreignKeys = [
        ForeignKey(
            entity = QuestionEntity::class,
            parentColumns = ["id"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["questionId"])]
)
data class OptionEntity(
    @PrimaryKey val id: Int,
    val questionId: Int,
    val value: String,
    val votes: Int
)

fun OptionEntity.toModel(): Option {
    return Option(
        id = id,
        value = value,
        votes = votes
    )
}
