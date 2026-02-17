package com.example.linkup.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.linkup.R
import com.example.linkup.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    var showTapText by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(2000)
        showTapText = true
    }

    Box(Modifier.fillMaxSize().background(LinkUpDarkBlue).clickable { onContinue() }) {
        Image(
            painter = painterResource(id = R.drawable.splash_img),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
        if (showTapText) {
            Text(
                "Tap to continue",
                color = LinkUpGrayText,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 100.dp)
            )
        }
    }
}