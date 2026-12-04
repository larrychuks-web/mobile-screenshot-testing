package com.newsvisuallab.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.newsvisuallab.domain.Illustration

@Composable
fun EditorialIllustration(
    illustration: Illustration,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    Box(
        modifier = modifier
            .aspectRatio(1.62f)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFDCE7E0)),
        contentAlignment = Alignment.BottomStart,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            when (illustration) {
                Illustration.CityMorning -> {
                    drawRect(Color(0xFFB9D5D1), size = size)
                    drawCircle(Color(0xFFFFD589), radius = w * 0.1f, center = Offset(w * 0.78f, h * 0.24f))
                    drawRect(Color(0xFF688783), topLeft = Offset(w * 0.06f, h * 0.43f), size = Size(w * 0.18f, h * 0.57f))
                    drawRect(Color(0xFF496D68), topLeft = Offset(w * 0.29f, h * 0.28f), size = Size(w * 0.23f, h * 0.72f))
                    drawRect(Color(0xFF809F91), topLeft = Offset(w * 0.57f, h * 0.48f), size = Size(w * 0.16f, h * 0.52f))
                    drawRect(Color(0xFF33534F), topLeft = Offset(w * 0.79f, h * 0.36f), size = Size(w * 0.16f, h * 0.64f))
                    for (x in listOf(0.1f, 0.17f, 0.34f, 0.43f, 0.62f, 0.84f, 0.9f)) {
                        drawRect(Color(0xFFFFE7AF), topLeft = Offset(w * x, h * 0.56f), size = Size(w * 0.025f, h * 0.045f))
                        drawRect(Color(0xFFFFE7AF), topLeft = Offset(w * x, h * 0.69f), size = Size(w * 0.025f, h * 0.045f))
                    }
                    drawRect(Color(0xFF64816B), topLeft = Offset(0f, h * 0.89f), size = Size(w, h * 0.11f))
                }

                Illustration.Parliament -> {
                    drawRect(Color(0xFFDFE5E8), size = size)
                    drawRect(Color(0xFFB6C5CB), topLeft = Offset(0f, h * 0.7f), size = Size(w, h * 0.3f))
                    drawRect(Color(0xFF586B74), topLeft = Offset(w * 0.12f, h * 0.48f), size = Size(w * 0.76f, h * 0.34f))
                    val roof = Path().apply {
                        moveTo(w * 0.08f, h * 0.48f)
                        lineTo(w * 0.5f, h * 0.23f)
                        lineTo(w * 0.92f, h * 0.48f)
                        close()
                    }
                    drawPath(roof, Color(0xFF788991))
                    for (index in 0..7) {
                        val x = w * (0.18f + index * 0.09f)
                        drawLine(Color(0xFFE0E7E9), Offset(x, h * 0.52f), Offset(x, h * 0.78f), strokeWidth = w * 0.012f)
                    }
                    drawRect(Color(0xFF34454B), topLeft = Offset(w * 0.4f, h * 0.62f), size = Size(w * 0.2f, h * 0.2f))
                }

                Illustration.Studio -> {
                    drawRect(Color(0xFF243A48), size = size)
                    drawCircle(Color(0xFF426275), radius = w * 0.31f, center = Offset(w * 0.73f, h * 0.36f))
                    drawCircle(Color(0xFFD7A579), radius = w * 0.13f, center = Offset(w * 0.47f, h * 0.41f))
                    drawRect(Color(0xFF758A90), topLeft = Offset(w * 0.37f, h * 0.53f), size = Size(w * 0.22f, h * 0.43f))
                    drawRect(Color(0xFFDA342C), topLeft = Offset(w * 0.04f, h * 0.81f), size = Size(w * 0.92f, h * 0.12f))
                    drawRect(Color(0xFFE9EFED), topLeft = Offset(w * 0.08f, h * 0.85f), size = Size(w * 0.31f, h * 0.025f))
                }
            }
        }
        if (label != null) {
            Text(
                text = label,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(Color(0xCC172127))
                    .padding(horizontal = 8.dp, vertical = 5.dp),
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.7.sp,
            )
        }
    }
}
