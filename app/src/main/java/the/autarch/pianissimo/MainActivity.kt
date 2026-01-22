package the.autarch.pianissimo

import android.content.pm.ActivityInfo
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import the.autarch.pianissimo.tone.ToneGenerator

class MainActivity: ComponentActivity() {

    private val toneGenerator = ToneGenerator()

    private val soundPool = SoundPool.Builder()
        .setMaxStreams(10)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        ).build()

    private val soundBank = mutableMapOf<Note, Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        val windowInsetsController = WindowInsetsControllerCompat(window, window.decorView)
        windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        // Add a listener to update the behavior of the toggle fullscreen button when
        // the system bars are hidden or revealed.
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { view, windowInsets ->
            // You can hide the caption bar even when the other system bars are visible.
            // To account for this, explicitly check the visibility of navigationBars()
            // and statusBars() rather than checking the visibility of systemBars().
            if (windowInsets.isVisible(WindowInsetsCompat.Type.navigationBars()) || windowInsets.isVisible(WindowInsetsCompat.Type.statusBars())) {
//                binding.toggleFullscreenButton.setOnClickListener {
//                    // Hide both the status bar and the navigation bar.
//                    windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
//                }
            } else {
//                binding.toggleFullscreenButton.setOnClickListener {
//                    // Show both the status bar and the navigation bar.
//                    windowInsetsController.show(WindowInsetsCompat.Type.systemBars())
//                }
            }
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
            ViewCompat.onApplyWindowInsets(view, windowInsets)
        }

        loadSounds()

        enableEdgeToEdge()

        setContent {
            CompositionLocalProvider(
                LocalSoundPool provides soundPool,
                LocalSoundBank provides soundBank,
                LocalToneGenerator provides toneGenerator,
            ) {
                AppContent()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        soundPool.release()
        soundBank.clear()
    }

    private fun loadSounds() {
        for (note in Note.notes) {
            soundBank[note] = soundPool.load(this, note.soundRef, 1)
        }
    }
}

val LocalToneGenerator = compositionLocalOf {
    ToneGenerator()
}

val LocalSoundPool = compositionLocalOf<SoundPool> {
    SoundPool.Builder().build()
}

val LocalSoundBank = compositionLocalOf<Map<Note, Int>> {
    emptyMap()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewAppContent() {
    CompositionLocalProvider(
        LocalSoundPool provides SoundPool.Builder().build(),
        LocalSoundBank provides emptyMap(),
        LocalToneGenerator provides ToneGenerator()
    ) {
        AppContent()
    }
}