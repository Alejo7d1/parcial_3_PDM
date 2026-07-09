package com.pdmcourse2026.basictemplate.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pdmcourse2026.basictemplate.data.model.Vote

@Entity(tableName = "votes")
data class VoteEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String?,
    val votes: Int
)

fun VoteEntity.toModel(): Vote {
    return Vote(
        id = id,
        name = name,
        imageUrl = imageUrl,
        votes = votes
    )
}

fun Vote.toEntity(): VoteEntity {
    return VoteEntity(
        id = id,
        name = name,
        imageUrl = imageUrl,
        votes = votes
    )
}
