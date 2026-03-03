package com.example.findtimekmp.ui.screens

import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.findtimekmp.TimeZoneHelper
import com.example.findtimekmp.TimeZoneHelperImpl
import com.example.findtimekmp.ui.components.MeetingDialog

@Composable
fun FindMeetingScreen(
    timezoneStrings: List<String>,
    timeZoneHelper: TimeZoneHelper = TimeZoneHelperImpl(),
    modifier: Modifier = Modifier
) {

    val listState = rememberLazyListState()
    var startTime by remember { mutableStateOf(8) }
    var endTime by remember { mutableStateOf(17) }
    val selectedTimeZones = remember {
        mutableStateMapOf<Int, Boolean>().apply {
            timezoneStrings.indices.forEach { put(it, true) }
        }
    }
    var showMeetingDialog by remember { mutableStateOf(false) }
    val meetingHours = remember { mutableStateListOf<Int>() }

    if (showMeetingDialog) {
        MeetingDialog(
            hours = meetingHours,
            onDismiss = {
                showMeetingDialog = false
            }
        )
    }
}