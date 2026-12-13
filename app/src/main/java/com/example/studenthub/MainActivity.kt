package com.example.studenthub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studenthub.ui.AboutScreen
import com.example.studenthub.ui.DetailScreen
import com.example.studenthub.ui.ListScreen
import com.example.studenthub.ui.StudentHubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentHubTheme {
                val nav = rememberNavController()
                NavHost(navController = nav, startDestination = "list") {
                    composable("list") {
                        ListScreen(
                            onOpenDetail = { id -> nav.navigate("detail/$id") },
                            onOpenAbout = { nav.navigate("about") }
                        )
                    }
                    composable(
                        "detail/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.IntType })
                    ) { entry ->
                        DetailScreen(entry.arguments?.getInt("id") ?: -1, onBack = { nav.popBackStack() })
                    }
                    composable("about") { AboutScreen(onBack = { nav.popBackStack() }) }
                }
            }
        }
    }
}
