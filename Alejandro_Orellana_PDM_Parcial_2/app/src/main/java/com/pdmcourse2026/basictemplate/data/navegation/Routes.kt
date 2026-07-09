package com.pdmcourse2026.basictemplate.data.navegation
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
sealed class Routes : NavKey {
    @Serializable
    data object Menu : Routes()

    @Serializable
    data object Votes : Routes()

    @Serializable
    data object Results : Routes()

    @Serializable
    data object Options : Routes()
}
