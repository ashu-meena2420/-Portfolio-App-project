package com.example.ashuportfolio.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ashuportfolio.theme.ObsidianBlack
import com.example.ashuportfolio.theme.DeepSpaceBlue
import com.example.ashuportfolio.theme.NeonCyan
import com.example.ashuportfolio.theme.NeonPurple
import com.example.ashuportfolio.theme.NeonBlue
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AnimatedBackground(content: @Composable () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "background")

    val angle1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "angle1"
    )

    val angle2 by infiniteTransition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "angle2"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize().background(ObsidianBlack)) {
            val width = size.width
            val height = size.height

            val radius1 = width * 0.8f
            val radius2 = width * 0.6f

            val cx1 = width / 2 + cos(Math.toRadians(angle1.toDouble())).toFloat() * width * 0.3f
            val cy1 = height / 2 + sin(Math.toRadians(angle1.toDouble())).toFloat() * height * 0.3f

            val cx2 = width / 2 + cos(Math.toRadians(angle2.toDouble())).toFloat() * width * 0.4f
            val cy2 = height / 2 + sin(Math.toRadians(angle2.toDouble())).toFloat() * height * 0.4f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NeonPurple.copy(alpha = 0.15f), Color.Transparent),
                    center = Offset(cx1, cy1),
                    radius = radius1
                ),
                radius = radius1,
                center = Offset(cx1, cy1)
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NeonCyan.copy(alpha = 0.15f), Color.Transparent),
                    center = Offset(cx2, cy2),
                    radius = radius2
                ),
                radius = radius2,
                center = Offset(cx2, cy2)
            )
            
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(NeonBlue.copy(alpha = 0.1f), Color.Transparent),
                    center = Offset(width * 0.8f, height * 0.2f),
                    radius = width * 0.7f
                ),
                radius = width * 0.7f,
                center = Offset(width * 0.8f, height * 0.2f)
            )
        }
        
        // Add a subtle noise or overlay if necessary, but just the content is fine here
        content()
    }
}
