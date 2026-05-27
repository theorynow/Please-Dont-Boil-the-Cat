package com.theorydev.please_dont_boil_the_cat.feature.bath.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.theorydev.please_dont_boil_the_cat.core.component.ComfortMeter
import com.theorydev.please_dont_boil_the_cat.core.component.GameActionButton
import org.jetbrains.compose.resources.painterResource
import pleasedontboilthecat.shared.generated.resources.Res
import pleasedontboilthecat.shared.generated.resources.sauna_cat
import pleasedontboilthecat.shared.generated.resources.sauna_menu_background
import pleasedontboilthecat.shared.generated.resources.venik

@Composable
fun BathScreen(
    bathId: String,
) {
    var saunaWhiskTrigger by remember { mutableIntStateOf(0) }
    val transition = rememberInfiniteTransition()
    val heatPulse by transition.animateFloat(
        initialValue = 0.68f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500),
            repeatMode = RepeatMode.Reverse,
        ),
    )
    val steamShift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5400),
            repeatMode = RepeatMode.Restart,
        ),
    )
    val players = remember(bathId) {
        listOf(
            BathPlayerUi("Miso", 18, CatTemperature.Sweet, 0.12f),
            BathPlayerUi("Bublik", 11, CatTemperature.Cold, 0.22f),
            BathPlayerUi("You", 24, CatTemperature.Hot, 0.78f, isCurrentPlayer = true),
            BathPlayerUi("Pixel", 9, CatTemperature.Sweet, 0.88f),
        )
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF170B05)),
    ) {
        val proposedCatWidth = maxWidth * 0.25f
        val catWidth = when {
            proposedCatWidth < 112.dp -> 112.dp
            proposedCatWidth > 190.dp -> 190.dp
            else -> proposedCatWidth
        }
        val catHeight = catWidth * 0.55f
        val catY = maxHeight * 0.64f
        val upperRowOffset = maxHeight * 0.14f
        val cardLift = 72.dp

        Image(
            painter = painterResource(Res.drawable.sauna_menu_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawBathAtmosphere(
                steamShift = steamShift,
                heatPulse = heatPulse,
            )
        }

        players.forEachIndexed { index, player ->
            val x = maxWidth * player.xFraction
            val currUpperRowOffset = if (index % 2 == 0) upperRowOffset else 0.dp
            val currentCatY = catY - currUpperRowOffset

            PlayerCard(
                player = player,
                modifier = Modifier
                    .offset(
                        x = x - 58.dp,
                        y = currentCatY - cardLift,
                    )
                    .width(116.dp),
            )

            SaunaCatImage(
                mirrorHorizontally = player.xFraction < 0.5f,
                saunaWhiskTrigger = if (player.isCurrentPlayer) saunaWhiskTrigger else 0,
                modifier = Modifier
                    .offset(
                        x = x - catWidth * 0.5f,
                        y = currentCatY,
                    )
                    .size(catWidth, catHeight),
            )
        }

        BathHud(
            comfortValue = 0.76f,
            onSaunaWhiskClick = {
                saunaWhiskTrigger += 1
            },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
private fun BathHud(
    comfortValue: Float,
    onSaunaWhiskClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(12.dp)
            .shadow(18.dp, RoundedCornerShape(28.dp))
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xCC211008))
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.16f),
                shape = RoundedCornerShape(28.dp),
            )
            .padding(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            GameActionButton(
                text = "Париться",
                accentColor = Color(0xFFFFC16B),
                overlayImage = Res.drawable.venik,
                modifier = Modifier.weight(1f),
                onClick = onSaunaWhiskClick,
            )

            ComfortMeter(
                value = comfortValue,
                modifier = Modifier.weight(1.55f),
            )

            GameActionButton(
                text = "Охладиться",
                accentColor = Color(0xFF72C7FF),
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SaunaCatImage(
    mirrorHorizontally: Boolean,
    saunaWhiskTrigger: Int,
    modifier: Modifier = Modifier,
) {
    val whiskProgress = remember { Animatable(1f) }

    LaunchedEffect(saunaWhiskTrigger) {
        if (saunaWhiskTrigger > 0) {
            whiskProgress.snapTo(0f)
            whiskProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 760),
            )
        }
    }

    BoxWithConstraints(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawOval(
                color = Color.Black.copy(alpha = 0.28f),
                topLeft = Offset(size.width * 0.10f, size.height * 0.74f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.80f, size.height * 0.18f),
            )
        }

        Image(
            painter = painterResource(Res.drawable.sauna_cat),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = if (mirrorHorizontally) -1f else 1f
                },
            contentScale = ContentScale.Fit,
        )

        if (saunaWhiskTrigger > 0 && whiskProgress.value < 1f) {
            val progress = whiskProgress.value
            val fade = when {
                progress < 0.18f -> progress / 0.18f
                progress > 0.82f -> (1f - progress) / 0.18f
                else -> 1f
            }.coerceIn(0f, 1f)
            val sweepX = -maxWidth * 0.10f + maxWidth * 0.42f * progress
            val lift = if (progress < 0.5f) progress else 1f - progress
            val sweepY = maxHeight * (0.02f + 0.14f * lift)

            Image(
                painter = painterResource(Res.drawable.venik),
                contentDescription = null,
                modifier = Modifier
                    .offset(x = sweepX, y = sweepY)
                    .fillMaxWidth(0.66f)
                    .aspectRatio(1408f / 768f)
                    .graphicsLayer {
                        alpha = fade
                        rotationZ = -22f + 42f * progress
                        scaleX = if (mirrorHorizontally) -1f else 1f
                    },
                contentScale = ContentScale.Fit,
            )
        }
    }
}

@Composable
private fun PlayerCard(
    player: BathPlayerUi,
    modifier: Modifier = Modifier,
) {
    val statusColor = player.temperature.color

    Column(
        modifier = modifier
            .shadow(10.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xD923140D))
            .border(
                width = 1.5.dp,
                color = statusColor.copy(alpha = 0.86f),
                shape = RoundedCornerShape(16.dp),
            )
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = player.name,
            color = Color(0xFFFFF0D0),
            fontWeight = FontWeight.Black,
            fontSize = 14.sp,
            maxLines = 1,
            style = MaterialTheme.typography.labelLarge.merge(
                androidx.compose.ui.text.TextStyle(
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.5f),
                        blurRadius = 3f,
                    ),
                ),
            ),
        )
        Text(
            text = "${player.coins} coins",
            color = Color(0xFFFFD777),
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            maxLines = 1,
        )
        Text(
            text = player.temperature.label,
            color = statusColor,
            fontWeight = FontWeight.Black,
            fontSize = 11.sp,
            maxLines = 1,
        )
    }
}

private fun DrawScope.drawBathAtmosphere(
    steamShift: Float,
    heatPulse: Float,
) {
    val w = size.width
    val h = size.height

    drawRect(
        brush = Brush.verticalGradient(
            listOf(
                Color.Transparent,
                Color(0xFFFF7A26).copy(alpha = 0.06f + heatPulse * 0.06f),
            ),
        ),
    )

    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                Color(0xFFFF9F3F).copy(alpha = 0.24f + heatPulse * 0.22f),
                Color.Transparent,
            ),
            center = Offset(w * 0.50f, h * 0.62f),
            radius = w * 0.25f,
        ),
        radius = w * 0.25f,
        center = Offset(w * 0.50f, h * 0.62f),
    )

    repeat(10) { index ->
        val baseX = w * (0.11f + index * 0.088f)
        val drift = if (index % 2 == 0) 1f else -1f
        val localProgress = (steamShift + index * 0.11f) % 1f
        val fade = when {
            localProgress < 0.22f -> localProgress / 0.22f
            localProgress > 0.78f -> (1f - localProgress) / 0.22f
            else -> 1f
        }.coerceIn(0f, 1f)
        val y = h * (0.20f + (index % 4) * 0.075f) - localProgress * h * 0.10f
        val path = Path().apply {
            moveTo(baseX, y + h * 0.14f)
            cubicTo(
                baseX + drift * w * 0.035f,
                y + h * 0.09f,
                baseX - drift * w * 0.045f,
                y + h * 0.05f,
                baseX + drift * w * 0.018f,
                y,
            )
        }
        drawPath(
            path = path,
            color = Color.White.copy(alpha = (0.08f + heatPulse * 0.05f) * fade),
            style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round),
        )
    }
}

private data class BathPlayerUi(
    val name: String,
    val coins: Int,
    val temperature: CatTemperature,
    val xFraction: Float,
    val isCurrentPlayer: Boolean = false,
)

private enum class CatTemperature(
    val label: String,
    val color: Color,
) {
    Hot(
        label = "HOT",
        color = Color(0xFFFF755F),
    ),
    Cold(
        label = "COLD",
        color = Color(0xFF7BC8FF),
    ),
    Sweet(
        label = "COMFY",
        color = Color(0xFFA5E887),
    ),
}
