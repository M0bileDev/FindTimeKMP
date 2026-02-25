package com.example.findtimekmp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomItem(
    val route: String,
    val icon: ImageVector,
    val iconContentDescription: String
)

val bottomNavigationItems = listOf(
    BottomItem(
        Route.TimeZoneRoute.title,
        Icons.Filled.Language,
        Route.TimeZoneRoute.title
    ),
    BottomItem(
        Route.FindTimeRoute.title,
        Icons.Filled.Place,
        Route.FindTimeRoute.title
    )
)