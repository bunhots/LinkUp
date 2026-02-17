package com.example.linkup.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite //search for the like... open eye?
import androidx.compose.material.icons.filled.FavoriteBorder // search for the closed eye
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.linkup.R
import com.example.linkup.ui.theme.*
import com.example.linkup.ui.components.LinkUpPrimaryButton
import com.example.linkup.ui.components.LinkUpTextField

@Composable
fun LoginScreen(onNavigate: (String) -> Unit) {
    var identity by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val canLogin = identity.isNotEmpty() && password.isNotEmpty() //

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LinkUpDarkBlue)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_trans),
            contentDescription = "LinkUp Logo",
            modifier = Modifier.size(100.dp)
        )

        Text(
            text = "Login to your account",
            color = Color.White,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        LinkUpTextField(
            value = identity,
            onValueChange = { identity = it },
            placeholder = "Username/Phone number"
        )

        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password", color = LinkUpGrayText) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val icon = if (passwordVisible) Icons.Default.Favorite else Icons.Default.FavoriteBorder
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(icon, null, tint = LinkUpGrayText)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(Modifier.height(24.dp))

        LinkUpPrimaryButton(
            text = "Login",
            onClick = { onNavigate("broadcast") },
            enabled = canLogin
        )

        TextButton(onClick = { onNavigate("register") }) {
            Text("Don't have an account? Register here", color = LinkUpGrayText)
        }
    }
}