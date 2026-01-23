package the.autarch.pianissimo.injection

import android.media.SoundPool
import androidx.compose.runtime.compositionLocalOf
import the.autarch.pianissimo.Note
import the.autarch.pianissimo.tone.ToneGenerator

val LocalSoundBank = compositionLocalOf<Map<Note, Int>> {
    emptyMap()
}