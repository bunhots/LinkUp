package com.example.linkup.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.example.linkup.ui.theme.LinkUpDarkBlue

@Composable
fun LinkUpScaffold(
    title: String,
    currentTab: String,
    onNavigate: (String) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            TopNavBar(
                title = title,
                onNavigate = onNavigate
            )
        },
        bottomBar = {
            BottomNavBar(
                activeTab = currentTab, // Matches your activeTab logic in React
                onNavigate = onNavigate
            )
        },
        containerColor = LinkUpDarkBlue,
        content = content
    )
}