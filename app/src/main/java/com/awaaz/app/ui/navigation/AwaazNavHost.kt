package com.awaaz.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.awaaz.app.ui.screens.home.HomeScreen
import com.awaaz.app.ui.screens.learning.LearningLoopScreen
import com.awaaz.app.ui.screens.onboarding.OnboardingScreen
import com.awaaz.app.ui.screens.progress.ProgressScreen

/** Single source of truth for navigation routes. */
object Routes {
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val LEARNING = "learning"
    const val PROGRESS = "progress"
}

@Composable
fun AwaazNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.ONBOARDING) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onStart = {
                    navController.navigate(Routes.HOME) {
                        // Don't let the user navigate back into onboarding.
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onStartSession = { navController.navigate(Routes.LEARNING) },
                onViewProgress = { navController.navigate(Routes.PROGRESS) },
            )
        }
        composable(Routes.LEARNING) {
            LearningLoopScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.PROGRESS) {
            ProgressScreen(onBack = { navController.popBackStack() })
        }
    }
}
