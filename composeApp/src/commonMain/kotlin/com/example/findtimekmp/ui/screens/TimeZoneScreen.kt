package com.example.findtimekmp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.TimeZoneHelper
import com.example.findtimekmp.TimeZoneHelperImpl
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.components.LocalTimeCard
import kotlinx.coroutines.delay

private const val TIME_MILLIS = 1000 * 60L // 1 second


@Composable
fun TimeZoneScreen(
    currentTimezoneStrings: SnapshotStateList<String>,
    timezoneHelper: TimeZoneHelper = TimeZoneHelperImpl(),
    modifier: Modifier = Modifier,
) {

    var time by remember { mutableStateOf(timezoneHelper.currentTime()) }
    val listState = rememberLazyListState()

    Column(modifier = modifier.fillMaxSize()) {

        LaunchedEffect(Unit) {
            delay(TIME_MILLIS)
            time = timezoneHelper.currentTime()
        }

        LocalTimeCard(
            city = time,
            time = time,
            date = time
        )
        Spacer(modifier = Modifier.size(16.dp))
    }
}

@Preview
@Composable
fun PreviewTimeZoneScreen() {
    FindTimeKMPTheme {
        TimeZoneScreen(SnapshotStateList())
    }
}

@Preview
@Composable
fun PreviewTimeZoneScreenDark() {
    FindTimeKMPTheme(darkTheme = true) {
        TimeZoneScreen(SnapshotStateList())
    }
}