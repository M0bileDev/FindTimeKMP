package com.example.findtimekmp.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.theme.FindTimeKMPTheme

@Composable
fun AnimNumberPicker(
    hour: Int,
    modifier: Modifier = Modifier,
    range: IntRange? = null,
    textStyle: TextStyle = LocalTextStyle.current,
    onStateChanged: (Int) -> Unit = {},
) {
    var hour by remember { mutableStateOf(hour) }

    Column(
        modifier = modifier
            .wrapContentSize()
            .width(IntrinsicSize.Min),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        LongPressButton(content = {
            Icon(imageVector = Icons.Filled.ArrowUpward, contentDescription = "")
        }, onValueChanged = {
            if (range == null || (hour + 1) in range) {
                hour++
            }
        })

        AnimatedContent(
            targetState = hour,
            transitionSpec = {
                if (targetState > initialState) {
                    slideInVertically { height -> height } + fadeIn() togetherWith
                            slideOutVertically { height -> -height } + fadeOut()
                } else {
                    slideInVertically { height -> -height } + fadeIn() togetherWith
                            slideOutVertically { height -> height } + fadeOut()
                }.using(
                    SizeTransform(clip = false)
                )
            }, label = "animated content"
        ) { targetCount ->
            onStateChanged(targetCount)
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "$targetCount",
                style = textStyle,
                textAlign = TextAlign.Center
            )
        }

        LongPressButton(content = {
            Icon(imageVector = Icons.Filled.ArrowDownward, contentDescription = "")
        }, onValueChanged = {
            if (range == null || (hour - 1) in range) {
                hour--
            }
        })
    }
}


@Preview
@Composable
fun PreviewAnimNumberPicker() {
    FindTimeKMPTheme {
        Surface {
            AnimNumberPicker(hour = 0, range = -10..10)
        }
    }
}

@Preview
@Composable
fun PreviewAnimNumberPickerDark() {
    FindTimeKMPTheme(true) {
        Surface {
            AnimNumberPicker(hour = 0, range = -10..10)
        }
    }
}