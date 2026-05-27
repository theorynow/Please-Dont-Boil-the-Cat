package com.theorydev.please_dont_boil_the_cat.core.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun GameActionButton(
    text: String,
    modifier: Modifier = Modifier,
    accentColor: Color = Color(0xFFFFB45F),
    overlayImage: DrawableResource? = null,
    onClick: () -> Unit = {},
) {
    val shape = RoundedCornerShape(22.dp)

    Box(
        modifier = modifier
            .height(64.dp)
            .shadow(
                elevation = 12.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.32f),
                spotColor = accentColor.copy(alpha = 0.34f),
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFC98343),
                        Color(0xFF8F4D25),
                    ),
                ),
            )
            .pressableScale(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRoundRect(
                color = accentColor.copy(alpha = 0.22f),
                topLeft = Offset(0f, 0f),
                size = size,
                cornerRadius = CornerRadius(22.dp.toPx(), 22.dp.toPx()),
            )

            val lineCount = 5
            repeat(lineCount) { index ->
                val y = size.height * (index + 1) / (lineCount + 1)
                drawRect(
                    color = Color.White.copy(alpha = 0.08f),
                    topLeft = Offset(size.width * 0.08f, y),
                    size = Size(size.width * 0.84f, 1.5.dp.toPx()),
                )
                drawRect(
                    color = Color.Black.copy(alpha = 0.10f),
                    topLeft = Offset(size.width * 0.08f, y + 2.5.dp.toPx()),
                    size = Size(size.width * 0.84f, 1.dp.toPx()),
                )
            }
        }

        overlayImage?.let {
            Image(
                painter = painterResource(it),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 4.dp)
                    .size(width = 86.dp, height = 48.dp)
                    .graphicsLayer {
                        rotationZ = -9f
                        translationY = -5.dp.toPx()
                    },
                contentScale = ContentScale.Fit,
            )
        }

        Text(
            text = text,
            modifier = Modifier.padding(
                start = if (overlayImage == null) 12.dp else 72.dp,
                end = 12.dp,
            ),
            color = Color(0xFFFFF5D4),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelLarge.merge(
                TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.62f),
                        blurRadius = 5f,
                    ),
                ),
            ),
        )
    }
}
