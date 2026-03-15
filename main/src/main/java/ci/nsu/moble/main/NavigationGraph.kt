package ci.nsu.moble.main

sealed class NavigationGraph(val route: String) {
    object Home : NavigationGraph("home")
    object ScreenOne : NavigationGraph("screen_one")
    object ScreenTwo : NavigationGraph("screen_two/{text}") {
        fun createRoute(text: String) = "screen_two/$text"
    }
}