package com.theorydev.please_dont_boil_the_cat.core.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ComfortMeter(
    value: Float,
    modifier: Modifier = Modifier,
    sweetSpotStart: Float = 0.42f,
    sweetSpotEnd: Float = 0.62f,
) {
    val safeValue = value.coerceIn(0f, 1f)
    val shape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier
            .height(96.dp)
            .shadow(
                elevation = 18.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.36f),
                spotColor = Color(0xFFFF9E3F).copy(alpha = 0.22f),
            )
            .clip(shape)
            .background(Color(0xAA2B160B)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val corner = CornerRadius(24.dp.toPx(), 24.dp.toPx())
            drawRoundRect(
                brush = Brush.verticalGradient(
                    listOf(
                        Color(0xFF7A3D1E),
                        Color(0xFF3A1B10),
                    ),
                ),
                cornerRadius = corner,
            )

            val trackLeft = 18.dp.toPx()
            val trackRight = size.width - 18.dp.toPx()
            val trackWidth = trackRight - trackLeft
            val trackHeight = 20.dp.toPx()
            val trackTop = size.height * 0.56f

            drawRoundRect(
                color = Color(0xFF1E2832),
                topLeft = Offset(trackLeft, trackTop),
                size = Size(trackWidth, trackHeight),
                cornerRadius = CornerRadius(trackHeight / 2f, trackHeight / 2f),
            )

            drawRoundRect(
                brush = Brush.horizontalGradient(
                    listOf(
                        Color(0xFF68B6FF),
                        Color(0xFF96DF86),
                        Color(0xFFFF8F4D),
                    ),
                    startX = trackLeft,
                    endX = trackRight,
                ),
                topLeft = Offset(trackLeft, trackTop),
                size = Size(trackWidth, trackHeight),
                cornerRadius = CornerRadius(trackHeight / 2f, trackHeight / 2f),
                alpha = 0.82f,
            )

            val sweetLeft = trackLeft + trackWidth * sweetSpotStart
            val sweetWidth = trackWidth * (sweetSpotEnd - sweetSpotStart)
            drawRoundRect(
                color = Color(0xFFFFF2A0),
                topLeft = Offset(sweetLeft, trackTop - 4.dp.toPx()),
                size = Size(sweetWidth, trackHeight + 8.dp.toPx()),
                cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx()),
                alpha = 0.64f,
            )

            val markerX = trackLeft + trackWidth * safeValue
            drawLine(
                color = Color.White,
                start = Offset(markerX, trackTop - 12.dp.toPx()),
                end = Offset(markerX, trackTop + trackHeight + 12.dp.toPx()),
                strokeWidth = 5.dp.toPx(),
                cap = StrokeCap.Round,
            )
            drawCircle(
                color = Color(0xFFFFE7A4),
                radius = 8.dp.toPx(),
                center = Offset(markerX, trackTop + trackHeight / 2f),
            )

            drawRoundRect(
                color = Color.White.copy(alpha = 0.22f),
                cornerRadius = corner,
                style = Stroke(width = 1.5.dp.toPx()),
            )
        }

        Text(
            text = "COMFORT",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp),
            color = Color(0xFFFFF3CF),
            fontSize = 15.sp,
            fontWeight = FontWeight.Black,
            style = MaterialTheme.typography.labelLarge,
        )
    }
}
