package com.example.findtimekmp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.findtimekmp.TimeZoneHelper
import com.example.findtimekmp.TimeZoneHelperImpl
import com.example.findtimekmp.ext.wasFound
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.getTimezones
import com.example.findtimekmp.ui.searchZones
import findtimekmp.composeapp.generated.resources.Res
import findtimekmp.composeapp.generated.resources.add
import findtimekmp.composeapp.generated.resources.cancel
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

fun isSelected(selectedStates: Map<Int, Boolean>, index: Int): Boolean {
    return (selectedStates.containsKey(index) && (true == selectedStates[index]))
}

@Composable
fun AddTimeZoneDialog(
    timezoneHelper: TimeZoneHelper = TimeZoneHelperImpl(),
    onAdd: (List<String>) -> Unit,
    onDismiss: () -> Unit
) = Dialog(
    onDismissRequest = onDismiss
) {

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val selectedStates = remember { SnapshotStateMap<Int, Boolean>() }
    val focusRequester = remember { FocusRequester() }
    val timeZoneStrings by remember {
        mutableStateOf(
            timezoneHelper.getTimeZoneStrings().toList()
        )
    }
    var searchValue by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Surface(
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.onBackground),
        shape = RoundedCornerShape(8.dp),
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                singleLine = true,
                value = searchValue,
                modifier = Modifier
                    .focusRequester(focusRequester)
                    .fillMaxWidth(),
                onValueChange = {
                    searchValue = it
                    if (searchValue.isEmpty()) {
                        coroutineScope.launch {
                            listState.animateScrollToItem(0)
                        }
                    }
                    val index = timeZoneStrings.searchZones(searchValue)
                    if (index.wasFound()) {
                        coroutineScope.launch {
                            listState.animateScrollToItem(index)
                        }
                    }
                },
                trailingIcon = {
                    IconButton(onClick = {
                        searchValue = ""
                        coroutineScope.launch {
                            listState.animateScrollToItem(0)
                        }
                    }) {
                        Icon(
                            Icons.Filled.Cancel,
                            tint = MaterialTheme.colorScheme.secondary,
                            contentDescription = "Cancel",
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.size(16.dp))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentPadding = PaddingValues(16.dp),
                state = listState,

                ) {
                itemsIndexed(timeZoneStrings) { i, timezone ->
                    Surface(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp)),
                        color = if (isSelected(selectedStates, i))
                            MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.background

                    ) {
                        Row(
                            modifier = Modifier
                                .height(40.dp)
                                .toggleable(
                                    value = isSelected(selectedStates, i),
                                    onValueChange = {
                                        selectedStates[i] = it
                                    })
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(timezone, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.size(16.dp))
            Row(
                modifier = Modifier.align(Alignment.End),
            ) {
                Button(
                    onClick = {
                        onDismiss()
                    }
                ) {
                    Text(text = stringResource(Res.string.cancel))
                }
                Spacer(modifier = Modifier.size(16.dp))
                Button(
                    onClick = {
                        onAdd(
                            timeZoneStrings.getTimezones(
                                selectedStates = selectedStates,
                            )
                        )
                    }
                ) {
                    Text(text = stringResource(Res.string.add))
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewAddTimeZoneDialog(){
    FindTimeKMPTheme {
        AddTimeZoneDialog(onAdd = {}, onDismiss = {})
    }
}

@Preview
@Composable
fun PreviewAddTimeZoneDialogDark(){
    FindTimeKMPTheme(true) {
        AddTimeZoneDialog(onAdd = {}, onDismiss = {})
    }
}