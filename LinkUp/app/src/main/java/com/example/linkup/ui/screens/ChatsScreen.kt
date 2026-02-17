package com.example.linkup.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.linkup.ui.theme.*
import com.example.linkup.ui.components.LinkUpScaffold

@Composable
fun ChatsScreen(onNavigate: (String) -> Unit) {
    val mockChats = listOf("Gerard", "Mikey", "Frank", "Lindsey") //

    LinkUpScaffold(title = "Chats", currentTab = "chats", onNavigate = onNavigate) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(mockChats) { contact ->
                ChatListItem(name = contact, onClick = { onNavigate("pm_chat") })
            }
        }
    }
}

@Composable
fun ChatListItem(name: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            Box(Modifier.size(48.dp).background(LinkUpTeal, CircleShape), contentAlignment = Alignment.Center) {
                Text(name.take(1), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Box(Modifier.size(12.dp).background(Color.Green, CircleShape).align(Alignment.BottomEnd).border(2.dp, LinkUpDarkBlue, CircleShape))
        }

        Column(Modifier.padding(start = 16.dp).weight(1f)) {
            Text(name, color = Color.White, fontWeight = FontWeight.Bold)
            Text("Last message preview...", color = LinkUpGrayText, maxLines = 1)
        }
        Text("10:32 AM", color = LinkUpGrayText, fontSize = 12.sp)
    }
}