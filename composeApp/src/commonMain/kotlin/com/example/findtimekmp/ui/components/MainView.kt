package com.example.findtimekmp.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.EmptyComposable
import com.example.findtimekmp.ui.topBarFun

@Composable
fun MainView(
    actionBarFun: topBarFun = { EmptyComposable() },
    modifier: Modifier = Modifier
) {
    val showAddDialog = remember { mutableStateOf(false) }
    val currentTimezoneStrings = remember { SnapshotStateList<String>() }
    val selectedIndex = remember { mutableIntStateOf(0)}

    FindTimeKMPTheme {

    }
}