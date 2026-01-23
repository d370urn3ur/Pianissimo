package the.autarch.pianissimo

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import the.autarch.pianissimo.injection.LocalSoundBank
import the.autarch.pianissimo.injection.LocalSoundPool
import java.util.concurrent.TimeUnit

@Composable
fun PianoKey(note: Note, modifier: Modifier = Modifier, displayMode: DisplayMode = DisplayMode.LETTER) {

    val player = if (LocalInspectionMode.current) {
        null
    } else {
        LocalSoundPool.current
    }
    val sounds = LocalSoundBank.current

    var pressed by remember { mutableStateOf(false) }
    
    val color by animateColorAsState(
        when (note.octavePos) {
            in Note.whiteKeys if (pressed) -> MaterialTheme.colorScheme.inverseSurface
            in Note.whiteKeys -> MaterialTheme.colorScheme.surface
            in Note.blackKeys if (pressed) -> MaterialTheme.colorScheme.inverseSurface
            in Note.blackKeys -> MaterialTheme.colorScheme.surfaceVariant
            else -> Color.Transparent
        }
    )

    val textColor by animateColorAsState(
        when (note.octavePos) {
            in Note.whiteKeys if (pressed) -> MaterialTheme.colorScheme.inverseOnSurface
            in Note.whiteKeys -> MaterialTheme.colorScheme.onSurface
            in Note.blackKeys if (pressed) -> MaterialTheme.colorScheme.inverseOnSurface
            in Note.blackKeys -> MaterialTheme.colorScheme.onSurfaceVariant
            else -> Color.Transparent
        }
    )

    val radius = 12.dp

    Box(
        modifier
            .pointerInput(Unit) {
                detectTapGestures(onPress = {
                    try {
                        pressed = true
                        val sound = sounds[note]!!
                        player?.play(sound, 1f, 1f, 0, 0, 1f)
                        awaitRelease()
                    } finally {
                        delay(TimeUnit.MILLISECONDS.toMillis(100))
                        pressed = false
                    }
                })
            }
            .border(
                1.dp,
                textColor,
                RoundedCornerShape(
                    bottomStart = radius,
                    bottomEnd = radius
                )
            )
            .background(
                color,
                RoundedCornerShape(
                    bottomStart = radius,
                    bottomEnd = radius
                )
            )
            .fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        if (displayMode != DisplayMode.NONE) {
            Text(
                when (displayMode) {
                    DisplayMode.LETTER -> note.letter
                    DisplayMode.LETTER_WITH_OCTAVE -> note.letter + "${note.octave}"
                    DisplayMode.SOLMIZATION -> note.sol
                    DisplayMode.SOLMIZATION_WITH_OCTAVE -> note.sol + "${note.octave}"
                },
                Modifier.padding(bottom = 16.dp),
                color = textColor,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

enum class DisplayMode {
    NONE, LETTER, LETTER_WITH_OCTAVE, SOLMIZATION, SOLMIZATION_WITH_OCTAVE
    ;

    val title: String
        get() = when (this) {
            NONE -> "-"
            LETTER -> "A"
            LETTER_WITH_OCTAVE -> "A1"
            SOLMIZATION -> "Sol"
            SOLMIZATION_WITH_OCTAVE -> "Sol1"
        }
}