package com.example.findtimekmp

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.findtimekmp.theme.FindTimeKMPTheme
import com.example.findtimekmp.ui.components.MainView
import findtimekmp.composeapp.generated.resources.Res
import findtimekmp.composeapp.generated.resources.find_meeting
import findtimekmp.composeapp.generated.resources.world_clocks
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(darkTheme: Boolean = isSystemInDarkTheme()) {
    Napier.base(DebugAntilog())
    FindTimeKMPTheme(darkTheme = darkTheme) {
        MainView(actionBarFun = { screenIndex ->
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary),
                title = {
                    val title = when (screenIndex) {
                        0 -> stringResource(Res.string.world_clocks)
                        else -> stringResource(Res.string.find_meeting)
                    }
                    Text(
                        text = title
                    )
                }
            )
        })
    }
}

@Preview
@Composable
fun PreviewApp() {
    App()
}

@Preview
@Composable
fun PreviewAppDark() {
    App(true)
}