package com.example.findtimekmp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.findtimekmp.theme.FindTimeKMPTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun <T> AnimatedSwipeDismiss(
    modifier: Modifier = Modifier,
    item: T,
    background: @Composable () -> Unit,
    content: @Composable () -> Unit,
    enter: EnterTransition = expandVertically(
        animationSpec = tween(
            durationMillis = 600,
        )
    ),
    exit: ExitTransition = shrinkVertically(
        animationSpec = tween(
            durationMillis = 300,
        )
    ),
    exitDuration: Long = 300L,
    onDismiss: (T) -> Unit
) {

    val scope = rememberCoroutineScope()
    val dismissState = rememberSwipeToDismissBoxState(
        SwipeToDismissBoxValue.Settled,
        SwipeToDismissBoxDefaults.positionalThreshold
    )
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = enter,
        exit = exit
    ) {
        SwipeToDismissBox(
            modifier = modifier,
            state = dismissState,
            backgroundContent = { background() },
            content = { content() },
            onDismiss = {
                scope.launch {
                    visible = false
                    delay(exitDuration)
                    onDismiss(item)
                }
            }
        )
    }
}

@Preview
@Composable
fun PreviewAnimatedSwipeDismiss() {
    FindTimeKMPTheme {

        var itemVisible by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            delay(500)
            itemVisible = true
        }

        if (itemVisible) {
            AnimatedSwipeDismiss(
                item = "Lorem ipsum",
                content = {
                    Row(
                        modifier = Modifier.fillMaxWidth().background(color = Color.Green)
                    ) { Text("Lorem ipsum") }
                },
                background = {
                    Row(
                        modifier = Modifier.fillMaxWidth().background(color = Color.Red)
                    ) { Text("Lorem ipsum") }
                },
                onDismiss = {
                    itemVisible = false
                })

        }
    }
}