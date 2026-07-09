package com.pdmcourse2026.basictemplate.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Question(
    val id: Int,
    val text: String,
    val options: List<Option>
)
