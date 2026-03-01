package com.example.findtimekmp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleUp
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.theme.FindTimeKMPTheme
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LongPressButton(
    content: @Composable () -> Unit,
    onValueChanged: () -> Unit,
    size: Dp? = null,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val scope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .then(if (size != null) Modifier.size(size) else Modifier.size(IconButtonDefaults.smallContainerSize()))
            .clip(CircleShape)
            .background(color = Color.Transparent, shape = CircleShape)
            .indication(
                interactionSource,
                ripple()
            )
            //pointerInput(Unit)
            //attaches a gesture detector to the composable, unit as key
            //means it never restarts
            .pointerInput(Unit) {
                coroutineScope {

                    //loops forever, waiting for a new gesture sequence each time,
                    //so after one tap/hold completes, it's ready for the next
                    awaitEachGesture {

                        //suspends until the user touches the screen, returns the pointer
                        //event with touch position.
                        val down = awaitFirstDown()

                        val press = PressInteraction.Press(down.position)

                        //notifies the ripple to start animating at the exact touch position
                        scope.launch { interactionSource.emit(press) }

                        //#region long tap
                        //starts a coroutine in the background
                        val job = launch {
                            //waits 300ms (long press threshold)
                            delay(300)

                            //if still held, starts calling onValueChanged() every 100ms repeatedly
                            while (true) {
                                onValueChanged()
                                delay(100)
                            }
                        }
                        //#endregion

                        //suspends until the finger is lifted or gesture is canceled
                        waitForUpOrCancellation()

                        //notifies the ripple to finish/fade out
                        scope.launch { interactionSource.emit(PressInteraction.Release(press)) }

                        //#region tap
                        //checks if the 300ms delay hasn't finished yet,
                        //meaning it was a short tap, not a long press
                        if (!job.isCompleted) {

                            //cancels the repeating job
                            job.cancel()

                            //calls onValueChanged() once for the single tap
                            onValueChanged()
                        }
                        //#endregion
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Preview
@Composable
fun PreviewLongPressButton() {
    FindTimeKMPTheme {
        LongPressButton(
            content = {
                Icon(Icons.Default.ArrowCircleUp, "")
            },
            onValueChanged = {}
        )
    }
}

@Preview
@Composable
fun PreviewLongPressButton56Dp() {
    FindTimeKMPTheme {
        LongPressButton(
            size = 56.dp,
            content = {
                Icon(Icons.Default.ArrowCircleUp, "")
            },
            onValueChanged = {}
        )
    }
}