package com.newsvisuallab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas

@Composable
fun LoadingFeedState(modifier: Modifier = Modifier) {
    val progressColor = MaterialTheme.colorScheme.primary
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Canvas(Modifier.size(38.dp)) {
            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = 255f,
                useCenter = false,
                topLeft = Offset(2.dp.toPx(), 2.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(
                    size.width - 4.dp.toPx(),
                    size.height - 4.dp.toPx(),
                ),
                style = Stroke(width = 4.dp.toPx()),
            )
        }
        Spacer(Modifier.height(16.dp))
        Text("Nachrichten werden geladen …", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(26.dp))
        repeat(2) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 6.dp)
                    .height(84.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
        }
    }
}

@Composable
fun EmptyFeedState(modifier: Modifier = Modifier) {
    FeedMessage(
        title = "Noch keine Meldungen",
        message = "Hier erscheinen neue Nachrichten, sobald es etwas zu berichten gibt.",
        modifier = modifier,
    )
}

@Composable
fun OfflineFeedState(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = {},
) {
    FeedMessage(
        title = "Du bist offline",
        message = "Verbinde dich mit dem Internet und lade die Nachrichten erneut.",
        actionLabel = "Erneut versuchen",
        onAction = onRetry,
        modifier = modifier,
    )
}

@Composable
fun ErrorFeedState(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = {},
) {
    FeedMessage(
        title = "Das hat nicht geklappt",
        message = message,
        actionLabel = "Noch einmal laden",
        onAction = onRetry,
        modifier = modifier,
    )
}

@Composable
private fun FeedMessage(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp, vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("M", color = MaterialTheme.colorScheme.primary, fontSize = 34.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(14.dp))
        Text(
            title,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(7.dp))
        Text(
            message,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp,
            lineHeight = 21.sp,
            textAlign = TextAlign.Center,
        )
        if (actionLabel != null) {
            Spacer(Modifier.height(18.dp))
            Button(onClick = onAction) {
                Text(actionLabel)
            }
        }
    }
}
