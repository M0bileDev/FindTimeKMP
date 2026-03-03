package com.example.findtimekmp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.TimeZoneHelper
import com.example.findtimekmp.TimeZoneHelperImpl
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.components.AnimatedSwipeDismiss
import com.example.findtimekmp.ui.components.LocalTimeCard
import com.example.findtimekmp.ui.components.TimeCard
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
            city = timezoneHelper.currentTimeZone(),
            time = time,
            date = timezoneHelper.getDate(timezoneHelper.currentTimeZone())
        )
        Spacer(modifier = Modifier.size(16.dp))
        LazyColumn(state = listState) {
            itemsIndexed(
                currentTimezoneStrings,
                key = { _, timezone -> timezone }) { _, timezoneString ->
                AnimatedSwipeDismiss(
                    modifier = Modifier.animateItem(),
                    item = timezoneString,
                    background = {
                        Box(
                            modifier
                                .fillMaxSize()
                                .height(50.dp)
                                .background(Color.Red)
                                .padding(vertical = 20.dp)
                        ) {
                            val alpha = 1f
                            Icon(
                                Icons.Filled.Delete,
                                contentDescription = "Delete",
                                modifier = Modifier
                                    .align(Alignment.CenterStart),
                                tint = Color.White.copy(alpha = alpha)
                            )
                            Icon(
                                Icons.Filled.Delete,
                                contentDescription = "Delete",
                                modifier = Modifier
                                    .align(Alignment.CenterEnd),
                                tint = Color.White.copy(alpha = alpha)
                            )
                        }
                    },
                    content = {
                        TimeCard(
                            timezone = timezoneString,
                            hours = timezoneHelper.hoursFromTimeZone(timezoneString),
                            time = timezoneHelper.getTime(timezoneString),
                            date = timezoneHelper.getDate(timezoneString)
                        )
                    },
                    onDismiss = { zone ->
                        if (currentTimezoneStrings.contains(zone)) {
                            currentTimezoneStrings.remove(zone)
                        }
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewTimeZoneScreen() {
    FindTimeKMPTheme {
        TimeZoneScreen(mutableStateListOf("Poland", "Portugal", "US/Alaska"))
    }
}

@Preview
@Composable
fun PreviewTimeZoneScreenDark() {
    FindTimeKMPTheme(darkTheme = true) {
        TimeZoneScreen(mutableStateListOf("Poland", "Portugal", "US/Alaska"))
    }
}