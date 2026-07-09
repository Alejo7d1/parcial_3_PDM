package com.pdmcourse2026.basictemplate.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Option(
    val id: Int,
    val value: String,
    val votes: Int
)
