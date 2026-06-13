package com.example.ashuportfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ashuportfolio.theme.AshuPortfolioTheme
import com.example.ashuportfolio.ui.screens.*
import com.example.ashuportfolio.ui.components.AnimatedBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDarkTheme = isSystemInDarkTheme()
            var isDarkTheme by remember { mutableStateOf(systemDarkTheme) }

            AshuPortfolioTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent
                ) {
                    AnimatedBackground {
                        val rootNavController = rememberNavController()

                        NavHost(
                            navController = rootNavController,
                            startDestination = "splash"
                        ) {
                            composable("splash") {
                                SplashScreen(onNavigateToMain = {
                                    rootNavController.navigate("main") {
                                        popUpTo("splash") { inclusive = true }
                                    }
                                })
                            }
                            composable("main") {
                                MainScreen(
                                    onNavigateToCertifications = { rootNavController.navigate("certifications") },
                                    onNavigateToExperience = { rootNavController.navigate("experience") },
                                    onNavigateToSettings = { rootNavController.navigate("settings") }
                                )
                            }
                            composable("certifications") {
                                CertificationsScreen(onBack = { rootNavController.popBackStack() })
                            }
                            composable("experience") {
                                ExperienceScreen(onBack = { rootNavController.popBackStack() })
                            }
                            composable("settings") {
                                SettingsScreen(
                                    onBack = { rootNavController.popBackStack() },
                                    isDarkTheme = isDarkTheme,
                                    onThemeChange = { isDarkTheme = it }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
