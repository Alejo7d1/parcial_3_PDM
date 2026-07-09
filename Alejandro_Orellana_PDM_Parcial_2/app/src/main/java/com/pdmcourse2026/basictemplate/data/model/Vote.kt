package com.pdmcourse2026.basictemplate.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Vote(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val votes: Int
)