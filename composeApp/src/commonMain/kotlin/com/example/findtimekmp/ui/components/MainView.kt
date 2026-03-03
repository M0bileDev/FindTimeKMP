package com.example.findtimekmp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.navigation.bottomNavigationItems
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.EmptyComposable
import com.example.findtimekmp.ui.screens.FindMeetingScreen
import com.example.findtimekmp.ui.screens.TimeZoneScreen
import com.example.findtimekmp.ui.topBarFun

@Composable
fun MainView(
    actionBarFun: topBarFun = { EmptyComposable() },
    modifier: Modifier = Modifier,
    showDialog: Boolean = false
) {
    var showAddDialog by remember { mutableStateOf(showDialog) }
    val currentTimezoneStrings = remember { mutableStateListOf<String>() }
    var selectedIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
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
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                bottomNavigationItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Color.White,
                            unselectedIconColor = Color.Black,
                            unselectedTextColor = Color.Black,
                            indicatorColor = MaterialTheme.colorScheme.primary,
                        ),
                        label = {
                            Text(item.route, style = MaterialTheme.typography.bodyMedium)
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.iconContentDescription
                            )
                        },
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            if (showAddDialog) {
                AddTimeZoneDialog(
                    onAdd = { newTimezones ->
                        newTimezones.forEach { zone ->
                            if (!currentTimezoneStrings.contains(zone)) {
                                currentTimezoneStrings.add(zone)
                            }
                        }
                        showAddDialog = false
                    },
                    onDismiss = {
                        showAddDialog = false
                    }
                )
            }
            when (selectedIndex) {
                0 -> TimeZoneScreen(
                    currentTimezoneStrings = currentTimezoneStrings,
                )

                1 -> FindMeetingScreen(
                    timezoneStrings = currentTimezoneStrings
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewMainView() {
    FindTimeKMPTheme {
        MainView()
    }
}

@Preview
@Composable
fun PreviewMainViewDark() {
    FindTimeKMPTheme(true) {
        MainView()
    }
}

@Preview
@Composable
fun PreviewMainView2() {
    FindTimeKMPTheme {
        MainView(showDialog = true)
    }
}

@Preview
@Composable
fun PreviewMainViewDark2() {
    FindTimeKMPTheme(true) {
        MainView(showDialog = true)
    }
}