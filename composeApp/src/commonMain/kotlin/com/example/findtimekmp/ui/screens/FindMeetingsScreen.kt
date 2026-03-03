package com.example.findtimekmp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.TimeZoneHelper
import com.example.findtimekmp.TimeZoneHelperImpl
import com.example.findtimekmp.TimeZoneHelperImpl.Companion.getSelectedTimeZones
import com.example.findtimekmp.TimeZoneHelperImpl.Companion.isSelected
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.components.MeetingDialog
import com.example.findtimekmp.ui.components.NumberTimeCard

@Composable
fun FindMeetingScreen(
    timezoneStrings: List<String>,
    timezoneHelper: TimeZoneHelper = TimeZoneHelperImpl(),
    modifier: Modifier = Modifier,
    showMeetingDialog: Boolean = false
) {

    val listState = rememberLazyListState()
    var startTime by remember { mutableStateOf(8) }
    var endTime by remember { mutableStateOf(17) }
    val selectedTimeZones = remember {
        mutableStateMapOf<Int, Boolean>().apply {
            timezoneStrings.indices.forEach { put(it, true) }
        }
    }
    var showMeetingDialog by remember { mutableStateOf(showMeetingDialog) }
    val meetingHours = remember { mutableStateListOf<Int>() }

    if (showMeetingDialog) {
        MeetingDialog(
            hours = meetingHours,
            onDismiss = {
                showMeetingDialog = false
            }
        )
    }
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.size(16.dp))
        Text(
            modifier = Modifier.fillMaxWidth().wrapContentWidth(), text = "Time Range",
            style = MaterialTheme.typography.headlineSmall.copy(color = MaterialTheme.colorScheme.onBackground)
        )
        Spacer(modifier = Modifier.size(16.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
                .wrapContentWidth(),
        ) {
            Spacer(modifier = Modifier.size(16.dp))
            NumberTimeCard(
                label = "Start",
                hour = startTime,
                onValueChanged = { newStartTime ->
                    startTime = newStartTime
                }
            )
            Spacer(modifier = Modifier.size(32.dp))
            NumberTimeCard(
                label = "End",
                hour = endTime,
                onValueChanged = { newEndTime ->
                    endTime = newEndTime
                }
            )
        }
        Spacer(modifier = Modifier.size(16.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 4.dp)

        ) {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(),
                text = "Time Zones",
                style = MaterialTheme.typography.headlineSmall.copy(color = MaterialTheme.colorScheme.onBackground)
            )
        }
        Spacer(modifier = Modifier.size(16.dp))
        LazyColumn(
            modifier = Modifier.weight(0.6f).fillMaxWidth(),
            state = listState,
            contentPadding = PaddingValues(16.dp)
        ) {
            itemsIndexed(timezoneStrings) { index, timezone ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(8.dp).fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = isSelected(
                                selectedTimeZones,
                                index
                            ),
                            onCheckedChange = { newCheck ->
                                selectedTimeZones[index] = newCheck
                            }
                        )
                        Text(modifier = Modifier.align(Alignment.CenterVertically), text = timezone)
                    }
                }
            }
        }
        Spacer(Modifier.weight(0.1f))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.2F)
                .padding(horizontal = 16.dp)

        ) {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primary),
                onClick = {
                    meetingHours.clear()
                    meetingHours.addAll(
                        timezoneHelper.search(
                            startTime,
                            endTime,
                            getSelectedTimeZones(timezoneStrings, selectedTimeZones)
                        )
                    )
                    showMeetingDialog = true
                }) {
                Text("Search")
            }
        }
        Spacer(Modifier.size(16.dp))
    }

}

@Preview
@Composable
fun PreviewFindMeetingScreen() {
    FindTimeKMPTheme {
        Box(Modifier.background(MaterialTheme.colorScheme.background)) {
            FindMeetingScreen(
                mutableStateListOf("Poland", "Portugal", "US/Alaska"),
                showMeetingDialog = true
            )
        }
    }
}

@Preview
@Composable
fun PreviewFindMeetingScreenDark() {
    FindTimeKMPTheme(true) {
        Box(Modifier.background(MaterialTheme.colorScheme.background)) {
            FindMeetingScreen(
                mutableStateListOf("Poland", "Portugal", "US/Alaska"),
                showMeetingDialog = true
            )
        }
    }
}

@Preview
@Composable
fun PreviewFindMeetingScreen2() {
    FindTimeKMPTheme {
        Box(Modifier.background(MaterialTheme.colorScheme.background)) {
            FindMeetingScreen(
                mutableStateListOf("Poland", "Portugal", "US/Alaska"),
            )
        }
    }
}

@Preview
@Composable
fun PreviewFindMeetingScreenDark2() {
    FindTimeKMPTheme(true) {
        Box(Modifier.background(MaterialTheme.colorScheme.background)) {
            FindMeetingScreen(
                mutableStateListOf("Poland", "Portugal", "US/Alaska"),
            )
        }
    }
}