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
import androidx.compose.runtime.MutableIntState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ir.arminniromandi.mybuilding.presentation.navigation.Screens.ScreensIntro
import ir.arminniromandi.mybuilding.presentation.ui.IntroScreens.GetInfo
import ir.arminniromandi.mybuilding.presentation.ui.IntroScreens.Intro
import ir.arminniromandi.mybuilding.presentation.ui.IntroScreens.SaveData
import ir.arminniromandi.mybuilding.presentation.viewModel.intro.IntroViewModel

private val SmoothDecelerateEasing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)
private val FastAccelerateEasing = CubicBezierEasing(0.4f, 0f, 1f, 1f)

@Composable
fun IntroNavHost(
    navController: NavHostController,
    viewModel: IntroViewModel,
    innerPadding: PaddingValues,
    unit: MutableIntState
) {
    NavHost(
        navController = navController,
        startDestination = ScreensIntro.Intro.screenName,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it / 4 },
                animationSpec = tween(durationMillis = 320, easing = SmoothDecelerateEasing)
            ) + fadeIn(
                animationSpec = tween(durationMillis = 260, easing = SmoothDecelerateEasing)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it / 6 },
                animationSpec = tween(durationMillis = 220, easing = FastAccelerateEasing)
            ) + fadeOut(
                animationSpec = tween(durationMillis = 180, easing = FastAccelerateEasing)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { it / 4 },
                animationSpec = tween(durationMillis = 300, easing = SmoothDecelerateEasing)
            ) + fadeIn(
                animationSpec = tween(durationMillis = 240, easing = SmoothDecelerateEasing)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it / 6 },
                animationSpec = tween(durationMillis = 220, easing = FastAccelerateEasing)
            ) + fadeOut(
                animationSpec = tween(durationMillis = 180, easing = FastAccelerateEasing)
            )
        },
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(ScreensIntro.Intro.screenName) {
            Intro(navController)
        }
        composable(ScreensIntro.GetBValue.screenName) {
            GetInfo(navController, unit, viewModel)
        }
        composable(ScreensIntro.SaveData.screenName) {
            SaveData(
                unit = unit,
                viewModel = viewModel,
                onBackToEdit = { navController.popBackStack() }
            )
        }
    }
}
