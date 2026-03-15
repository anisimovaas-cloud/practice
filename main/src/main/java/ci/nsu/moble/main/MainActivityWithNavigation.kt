package ci.nsu.moble.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ci.nsu.moble.main.ui.Screens.ScreenOneContent
import ci.nsu.moble.main.ui.Screens.ScreenTwoContent
import ci.nsu.moble.main.ui.theme.PracticeTheme
import java.net.URLDecoder
import java.net.URLEncoder
import kotlin.text.Charsets.UTF_8

class MainActivityWithNavigation : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                NavigationApp()
            }
        }
    }
}

@Composable
fun NavigationApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomAppBar {
                NavigationBarItem(
                    icon = { Text("🏠") },
                    label = { Text("Главная") },
                    selected = currentRoute == NavigationGraph.Home.route ||
                            currentRoute?.startsWith("screen_two") == true,
                    onClick = {
                        navController.navigate(NavigationGraph.Home.route) {
                            popUpTo(NavigationGraph.Home.route) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Text("1️⃣") },
                    label = { Text("Экран 1") },
                    selected = currentRoute == NavigationGraph.ScreenOne.route,
                    onClick = {
                        navController.navigate(NavigationGraph.ScreenOne.route)
                    }
                )
                NavigationBarItem(
                    icon = { Text("2️⃣") },
                    label = { Text("Экран 2") },
                    selected = currentRoute?.startsWith("screen_two") == true,
                    onClick = {
                        navController.navigate(NavigationGraph.ScreenTwo.createRoute(""))
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavigationGraph.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(NavigationGraph.Home.route) {
                HomeScreenContent(
                    onNavigateToIntentExample = {
                        val intent = Intent(context, MainActivity::class.java)
                        context.startActivity(intent)
                    }
                )
            }

            composable(NavigationGraph.ScreenOne.route) {
                ScreenOneContent(
                    onSendToScreenTwo = { text ->
                        val encodedText = URLEncoder.encode(text, UTF_8.toString())
                        navController.navigate(NavigationGraph.ScreenTwo.createRoute(encodedText))
                    }
                )
            }

            composable(
                route = NavigationGraph.ScreenTwo.route,
                arguments = listOf(
                    navArgument("text") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val text = backStackEntry.arguments?.getString("text") ?: ""
                val decodedText = URLDecoder.decode(text, UTF_8.toString())
                ScreenTwoContent(receivedText = decodedText)
            }
        }
    }
}

@Composable
fun HomeScreenContent(onNavigateToIntentExample: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Главный экран с навигацией")
        Button(
            onClick = onNavigateToIntentExample,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Перейти в новое окно")
        }
    }
}