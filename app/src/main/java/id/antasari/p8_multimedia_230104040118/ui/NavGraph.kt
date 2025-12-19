package id.antasari.p8_multimedia_230104040118.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import id.antasari.p8_multimedia_230104040118.ui.gallery.CameraGalleryScreen
import id.antasari.p8_multimedia_230104040118.ui.home.HomeScreen
import id.antasari.p8_multimedia_230104040118.ui.player.AudioPlayerScreen
import id.antasari.p8_multimedia_230104040118.ui.recorder.AudioRecorderScreen
import id.antasari.p8_multimedia_230104040118.ui.video.VideoPlayerScreen

@Composable
fun AppNavHost(startDestination: String = Screen.Home.route) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Home.route) {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable(Screen.AudioRecorder.route) {
            AudioRecorderScreen(
                onBack = { navController.popBackStack() },
                onNavigateToPlayer = { route -> navController.navigate(route) }
            )
        }
        composable(
            route = Screen.AudioPlayer.route,
            arguments = listOf(navArgument("audioPath") { type = NavType.StringType })
        ) { backStackEntry ->
            val audioPath = backStackEntry.arguments?.getString("audioPath").orEmpty()
            AudioPlayerScreen(
                onBack = { navController.popBackStack() },
                audioPathEncoded = audioPath
            )
        }
        composable(Screen.VideoPlayer.route) {
            VideoPlayerScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.CameraGallery.route) {
            CameraGalleryScreen(onBack = { navController.popBackStack() })
        }
    }
}
