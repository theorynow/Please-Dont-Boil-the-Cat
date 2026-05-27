package com.theorydev.please_dont_boil_the_cat.feature.menu.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.theorydev.please_dont_boil_the_cat.core.component.DefaultAppButton
import org.jetbrains.compose.resources.painterResource
import pleasedontboilthecat.shared.generated.resources.Res
import pleasedontboilthecat.shared.generated.resources.app_logo
import pleasedontboilthecat.shared.generated.resources.private_bathroom_towel_texture
import pleasedontboilthecat.shared.generated.resources.sauna_menu_background

@Composable
fun MenuScreen(
    onPublicBathroomClick: () -> Unit,
    onPrivateBathroomClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(Res.drawable.sauna_menu_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.54f)),
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 28.dp, vertical = 44.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 430.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(28.dp),
            ) {
                Image(
                    painter = painterResource(Res.drawable.app_logo),
                    contentDescription = "Please, don't boil the cat",
                    modifier = Modifier
                        .widthIn(max = 250.dp)
                        .fillMaxWidth(0.62f)
                        .aspectRatio(940f / 913f),
                    contentScale = ContentScale.Fit,
                )

                DefaultAppButton(
                    text = "Join the public bathroom",
                    onClick = onPublicBathroomClick,
                )

                DefaultAppButton(
                    text = "Join the private bathroom",
                    texture = Res.drawable.private_bathroom_towel_texture,
                    onClick = onPrivateBathroomClick,
                )
            }
        }
    }
}
