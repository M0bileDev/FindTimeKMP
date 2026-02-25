package com.example.findtimekmp.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.EmptyComposable
import com.example.findtimekmp.ui.topBarFun

@Composable
fun MainView(
    actionBarFun: topBarFun = { EmptyComposable() },
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    val currentTimezoneStrings = remember { SnapshotStateList<String>() }
    var selectedIndex by remember { mutableIntStateOf(0) }

    FindTimeKMPTheme {
        Scaffold(
            topBar = {
                actionBarFun(selectedIndex)
            },
            floatingActionButton = {
                if (selectedIndex == 0) {

                    FloatingActionButton(
                        modifier = Modifier
                            .padding(16.dp),
                        shape = FloatingActionButtonDefaults.largeShape,
                        containerColor = MaterialTheme.colorScheme.secondary,
                        onClick = {
                            showAddDialog = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Timezone"
                        )
                    }
                }
            }
        ) {

        }
    }
}