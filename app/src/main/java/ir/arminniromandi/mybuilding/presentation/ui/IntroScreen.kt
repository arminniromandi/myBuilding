package ir.arminniromandi.mybuilding.presentation.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import ir.arminniromandi.mybuilding.presentation.navigation.navHost.IntroNavHost
import ir.arminniromandi.mybuilding.presentation.viewModel.intro.IntroViewModel

@Composable
fun IntroScreen() {
    val viewModel = hiltViewModel<IntroViewModel>()
    val navController = rememberNavController()

    val unit = remember {
        mutableIntStateOf(viewModel.count.value.takeIf { it > 0 } ?: 4)
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            IntroNavHost(
                navController = navController,
                viewModel = viewModel,
                innerPadding = PaddingValues(0.dp),
                unit = unit
            )
        }
    }
}
