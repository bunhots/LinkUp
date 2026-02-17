package com.example.linkup.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.linkup.ui.theme.*
import com.example.linkup.ui.components.LinkUpTextField
import com.example.linkup.ui.components.LinkUpScaffold

@Composable
fun BroadcastScreen(onNavigate: (String) -> Unit) {
    var message by remember { mutableStateOf("") }
    val broadcasts = remember { mutableStateListOf<String>() } //

    LinkUpScaffold(title = "Broadcast", currentTab = "broadcast", onNavigate = onNavigate) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Text("2 users nearby", color = LinkUpTeal, fontWeight = FontWeight.Bold) //

            LazyColumn(modifier = Modifier.weight(1f).padding(vertical = 16.dp)) {
                items(broadcasts) { msg ->
                    Text("User: $msg", color = Color.White, modifier = Modifier.padding(vertical = 4.dp))
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.weight(1f)) {
                    LinkUpTextField(value = message, onValueChange = { message = it }, placeholder = "Message")
                }
                IconButton(
                    onClick = { if(message.isNotBlank()) { broadcasts.add(message); message = "" } },
                    modifier = Modifier.padding(start = 8.dp).background(LinkUpTeal, CircleShape)
                ) {
                    Icon(Icons.Default.Send, null, tint = Color.White)
                }
            }
        }
    }
}