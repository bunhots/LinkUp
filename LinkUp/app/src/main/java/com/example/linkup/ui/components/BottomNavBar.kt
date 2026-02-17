package com.example.linkup.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home // search for chat bubble icon
import androidx.compose.material.icons.filled.Place // search for radar icon
import androidx.compose.material.icons.filled.Warning // search for megaphone type icon
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.linkup.ui.theme.LinkUpDarkBlue
import com.example.linkup.ui.theme.LinkUpGrayText
import com.example.linkup.ui.theme.LinkUpTeal

@Composable
fun BottomNavBar(
    activeTab: String,
    onNavigate: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(LinkUpDarkBlue)
            .border(width = 1.dp, color = LinkUpTeal.copy(alpha = 0.2f)),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavBarItem(
            label = "Broadcast",
            icon = Icons.Default.Warning,
            isSelected = activeTab == "broadcast",
            onClick = { onNavigate("broadcast") }
        )
        NavBarItem(
            label = "Chats",
            icon = Icons.Default.Home,
            isSelected = activeTab == "chats",
            onClick = { onNavigate("chats") }
        )
        NavBarItem(
            label = "Discover",
            icon = Icons.Default.Place,
            isSelected = activeTab == "discover",
            onClick = { onNavigate("discover") }
        )
    }
}

@Composable
private fun NavBarItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val contentColor = if (isSelected) Color.White else LinkUpGrayText

    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            color = contentColor,
            fontSize = 12.sp
        )
    }
}