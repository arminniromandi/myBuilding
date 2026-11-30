package ir.arminniromandi.mybuilding.presentation.navigation.navHost

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ir.arminniromandi.mybuilding.presentation.navigation.Screens.HomeScreens
import ir.arminniromandi.mybuilding.presentation.screen.ShowBUnit
import ir.arminniromandi.mybuilding.presentation.ui.homeScreens.AddCostScreen
import ir.arminniromandi.mybuilding.presentation.ui.homeScreens.Home
import ir.arminniromandi.mybuilding.presentation.ui.homeScreens.NoteScreen
import ir.arminniromandi.mybuilding.presentation.ui.homeScreens.ShowCost
import ir.arminniromandi.mybuilding.presentation.viewModel.home.MainViewModel

private val SmoothDecelerateEasing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)
private val FastAccelerateEasing = CubicBezierEasing(0.4f, 0f, 1f, 1f)

@Composable
fun MainNavHost(
    navController: NavHostController,
    innerPadding: PaddingValues,
    myViewModel: MainViewModel
) {
    NavHost(
        navController = navController,
        startDestination = HomeScreens.Home.screenName,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it / 6 },
                animationSpec = tween(durationMillis = 300, easing = SmoothDecelerateEasing)
            ) + fadeIn(
                animationSpec = tween(durationMillis = 240, easing = SmoothDecelerateEasing)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it / 8 },
                animationSpec = tween(durationMillis = 200, easing = FastAccelerateEasing)
            ) + fadeOut(
                animationSpec = tween(durationMillis = 160, easing = FastAccelerateEasing)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { it / 6 },
                animationSpec = tween(durationMillis = 280, easing = SmoothDecelerateEasing)
            ) + fadeIn(
                animationSpec = tween(durationMillis = 220, easing = SmoothDecelerateEasing)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it / 8 },
                animationSpec = tween(durationMillis = 200, easing = FastAccelerateEasing)
            ) + fadeOut(
                animationSpec = tween(durationMillis = 160, easing = FastAccelerateEasing)
            )
        },
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(HomeScreens.Home.screenName) { Home(navController, myViewModel) }
        composable(HomeScreens.Note.screenName) { NoteScreen() }
        composable(HomeScreens.Add.screenName) { AddCostScreen(navController) }
        composable(HomeScreens.ShowBUnit.screenName) { ShowBUnit(onBack = { navController.popBackStack() }) }
        composable(HomeScreens.Cost.screenName) { ShowCost(navController) }
    }
}
