package com.example.linkup.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.linkup.ui.theme.*

@Composable
fun DiscoverScreen(onNavigate: (String) -> Unit) {
    var isScanning by remember { mutableStateOf(false) }
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2000, easing = LinearEasing))
    )

    Box(Modifier.fillMaxSize().background(LinkUpDarkBlue), contentAlignment = Alignment.Center) {
        // Background Circles
        repeat(3) { i ->
            Box(Modifier.size((120 + (i * 80)).dp).border(1.dp, LinkUpTeal.copy(0.2f), CircleShape))
        }

        if (isScanning) {
            Canvas(Modifier.size(300.dp).rotate(rotation)) {
                drawArc(
                    brush = Brush.sweepGradient(listOf(Color.Transparent, LinkUpTeal)),
                    startAngle = 0f, sweepAngle = 60f, useCenter = true
                )
            }
        }

        Button(
            onClick = { isScanning = !isScanning },
            shape = CircleShape,
            modifier = Modifier.size(80.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LinkUpTeal)
        ) {
            Text("Go")
        }
    }
}