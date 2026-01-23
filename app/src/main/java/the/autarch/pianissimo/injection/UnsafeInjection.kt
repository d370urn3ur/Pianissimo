package the.autarch.pianissimo.injection

import android.media.SoundPool
import androidx.compose.runtime.compositionLocalOf
import the.autarch.pianissimo.tone.ToneGenerator

val LocalToneGenerator = compositionLocalOf {
    ToneGenerator()
}

val LocalSoundPool = compositionLocalOf<SoundPool> {
    SoundPool.Builder().build()
}