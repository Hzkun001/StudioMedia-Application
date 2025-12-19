package id.antasari.p8_multimedia_230104040118.ui

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Multimedia Studio")
    object AudioRecorder : Screen("audio_recorder", "Audio Recorder")
    object AudioPlayer : Screen("audio_player/{audioPath}", "Audio Player") {
        fun createRoute(audioPath: String) = "audio_player/$audioPath"
    }
    object VideoPlayer : Screen("video_player", "Video Player")
    object CameraGallery : Screen("camera_gallery", "Camera & Gallery")
}
