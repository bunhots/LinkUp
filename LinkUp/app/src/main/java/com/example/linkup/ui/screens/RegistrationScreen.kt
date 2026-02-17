package com.example.linkup.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.linkup.R
import com.example.linkup.ui.theme.*
import com.example.linkup.ui.components.LinkUpPrimaryButton
import com.example.linkup.ui.components.LinkUpTextField

@Composable
fun RegistrationScreen(onNavigate: (String) -> Unit) {
    var username by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf<String?>(null) }

    val canRegister = username.isNotEmpty() && phone.isNotEmpty() &&
            password.length >= 8 && password == confirmPassword //

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LinkUpDarkBlue)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(painterResource(id = R.drawable.logo_trans), null, Modifier.size(96.dp))

        Text("Create your new account", color = Color.White, modifier = Modifier.padding(vertical = 32.dp))

        LinkUpTextField(value = username, onValueChange = { username = it }, placeholder = "Username")
        LinkUpTextField(value = phone, onValueChange = { phone = it }, placeholder = "Phone number")
        LinkUpTextField(value = password, onValueChange = { password = it }, placeholder = "Password", isPassword = true)
        LinkUpTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, placeholder = "Re-enter password", isPassword = true)

        if (passwordError != null) {
            Text(text = passwordError!!, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        LinkUpPrimaryButton(
            text = "Register",
            onClick = { onNavigate("broadcast") },
            enabled = canRegister
        )
    }
}