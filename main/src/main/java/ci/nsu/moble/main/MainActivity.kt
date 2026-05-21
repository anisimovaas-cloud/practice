package ci.nsu.moble.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen(
                openSecondActivity = {
                    val intent = Intent(this, SecondActivity::class.java)
                    intent.putExtra("message", "Второй экран")
                    startActivity(intent)
                }
            )
        }
    }
}

sealed class BottomItem(val route: String, val title: String) {
    object Home : BottomItem("home", "Главная")
    object Profile : BottomItem("profile", "Профиль")
    object Settings : BottomItem("settings", "Настройки")
}

@Composable
fun MainScreen(openSecondActivity: () -> Unit) {
    val navController = rememberNavController()

    val items = listOf(
        BottomItem.Home,
        BottomItem.Profile,
        BottomItem.Settings
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentRoute =
                    navController.currentBackStackEntryAsState().value?.destination?.route

                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        },
                        icon = {},
                        label = { Text(item.title) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = BottomItem.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomItem.Home.route) {
                HomeScreen(openSecondActivity)
            }
            composable(BottomItem.Profile.route) {
                SimpleScreen("Экран профиля")
            }
            composable(BottomItem.Settings.route) {
                SimpleScreen("Экран настроек")
            }
        }
    }
}

@Composable
fun HomeScreen(openSecondActivity: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Главный экран")
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = openSecondActivity) {
            Text("Перейти во вторую Activity")
        }
    }
}

@Composable
fun SimpleScreen(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text)
    }
}