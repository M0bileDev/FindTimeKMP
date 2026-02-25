package com.example.findtimekmp.navigation

sealed class Route(val title: String) {
    data object TimeZoneRoute : Route("Timezones")
    data object FindTimeRoute : Route("Find Time")
}