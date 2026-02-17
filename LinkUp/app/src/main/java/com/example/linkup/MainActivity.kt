package com.example.linkup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.linkup.navigation.LinkUpNavHost
import com.example.linkup.ui.theme.LinkUpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LinkUpTheme {
                val navController = rememberNavController()
                LinkUpNavHost(navController = navController)
            }
        }
    }
}