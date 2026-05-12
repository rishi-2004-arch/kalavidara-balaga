package com.example.kalavidarabalagaapplication.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalavidarabalagaapplication.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashComplete: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash")

    // Pulsing animation for the icon
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // Fade in animation
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(1200, easing = EaseOutCubic),
        label = "fade"
    )

    // Subtitle slide up
    var subtitleVisible by remember { mutableStateOf(false) }
    val subtitleAlpha by animateFloatAsState(
        targetValue = if (subtitleVisible) 1f else 0f,
        animationSpec = tween(800, easing = EaseOutCubic),
        label = "subtitleFade"
    )

    LaunchedEffect(Unit) {
        visible = true
        delay(600)
        subtitleVisible = true
        delay(2400)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        SaffronDark,
                        SaffronPrimary,
                        MaroonSecondary,
                        MaroonDark
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Decorative circles in background
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(0.1f)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(GoldTertiary, GoldTertiary.copy(alpha = 0f))
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(32.dp)
                .alpha(alpha)
        ) {
            // Traditional lamp icon using emoji
            Text(
                text = "🪔",
                fontSize = 72.sp,
                modifier = Modifier.scale(scale)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // App Title in Kannada-inspired style
            Text(
                text = "ಕಲಾವಿದರ ಬಳಗ",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    shadow = Shadow(
                        color = MaroonDark,
                        offset = Offset(2f, 4f),
                        blurRadius = 8f
                    )
                ),
                color = GoldLight,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "KALAVIDARA BALAGA",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                ),
                color = OnPrimaryLight.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Decorative divider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.alpha(subtitleAlpha)
            ) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(2.dp)
                        .background(GoldTertiary)
                )
                Text(
                    text = " ✦ ",
                    color = GoldTertiary,
                    fontSize = 16.sp
                )
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(2.dp)
                        .background(GoldTertiary)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Folk Artist Talent Hub",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 2.sp
                ),
                color = GoldLight.copy(alpha = 0.85f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(subtitleAlpha)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Connecting Traditional Artists\nwith the World",
                style = MaterialTheme.typography.bodyLarge,
                color = OnPrimaryLight.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(subtitleAlpha)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Decorative bottom element
            Text(
                text = "🎭  🥁  🎶  🪘  🎪",
                fontSize = 24.sp,
                modifier = Modifier.alpha(subtitleAlpha),
                letterSpacing = 8.sp
            )
        }
    }
}
