package com.example.findtimekmp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findtimekmp.theme.FindTimeKMPTheme

@Composable
fun NumberTimeCard(
    label: String,
    hour: Int,
    onValueChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.CenterVertically),
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onBackground)
            )
            Spacer(modifier = Modifier.size(16.dp))
            AnimNumberPicker(
                hour = hour,
                range = IntRange(0, 23),
                onStateChanged = onValueChanged
            )
        }
    }
}

@Preview
@Composable
fun PreviewNumberTimeCard() {
    FindTimeKMPTheme {
        NumberTimeCard(
            "Lorem ipsum",
            0,
            onValueChanged = {}
        )
    }
}

@Preview
@Composable
fun PreviewNumberTimeCardDark() {
    FindTimeKMPTheme(true) {
        NumberTimeCard(
            "Lorem ipsum",
            0,
            onValueChanged = {}
        )
    }
}