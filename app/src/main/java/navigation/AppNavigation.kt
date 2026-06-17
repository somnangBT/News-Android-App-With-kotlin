package navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.screens.HomeScreen
import com.example.myapplication.screens.Login.LoginScreen
import com.example.myapplication.screens.WelcomeScreen
import com.example.myapplication.screens.register.RegisterScreen
import com.example.myapplication.screens.MatchDetailScreen
import com.example.myapplication.viewmodel.FootballViewModel

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MyApp() {

    val navController = rememberNavController()
    val footballViewModel: FootballViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        // ---------------- WELCOME ----------------
        composable(
            route = "welcome",
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -300 },
                    animationSpec = tween(300)
                ) + fadeOut(animationSpec = tween(300))
            }
        ) {
            WelcomeScreen(navController)
        }

        // ---------------- LOGIN ----------------
        composable(route = "login") {
            LoginScreen(navController)
        }

        // ---------------- REGISTER ----------------
        composable(route = "register") {
            RegisterScreen(navController)
        }

        // ---------------- HOME ----------------
        composable(route = "home") {
            HomeScreen(navController, footballViewModel)
        }

        // ---------------- DETAIL ----------------
        composable(
            route = "matchDetail/{matchId}"
        ) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getString("matchId")
            val match = footballViewModel.matches.find { it.matchId == matchId }
            MatchDetailScreen(navController, match)
        }
    }
}