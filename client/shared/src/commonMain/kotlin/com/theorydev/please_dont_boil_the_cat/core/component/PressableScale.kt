package com.theorydev.please_dont_boil_the_cat.core.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role

@Composable
fun rememberPressableScaleModifier(
    pressedScale: Float = 0.94f,
): Pair<Modifier, MutableInteractionSource> {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressedScale else 1f,
        animationSpec = spring(
            dampingRatio = 0.56f,
            stiffness = 520f,
        ),
    )

    return Modifier
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .let { it to interactionSource }
}

@Composable
fun Modifier.pressableScale(
    onClick: () -> Unit,
    pressedScale: Float = 0.94f,
): Modifier {
    val (scaleModifier, interactionSource) = rememberPressableScaleModifier(pressedScale)

    return scaleModifier
        .then(this)
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            role = Role.Button,
            onClick = onClick,
        )
}
