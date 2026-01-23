package the.autarch.pianissimo.tone

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sin

/**
 * Initial class to play tones using the AudioTrack API.
 *
 * NOTE: Unused
 */
class ToneGenerator {

    private val sampleRate = 44100

    private val bufferSize = AudioTrack.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_OUT_MONO,
        AudioFormat.ENCODING_PCM_16BIT
    )

    private val audioTrack = AudioTrack(
        AudioManager.STREAM_MUSIC,
        sampleRate,
        AudioFormat.CHANNEL_OUT_MONO,
        AudioFormat.ENCODING_PCM_16BIT,
        bufferSize,
        AudioTrack.MODE_STREAM
    )

//    private val audioTrack2 = AudioTrack.Builder()
//        .setAudioAttributes(
//            AudioAttributes.Builder()
//                .setUsage(AudioAttributes.USAGE_GAME)
//                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
//                .build()
//        )
//        .setAudioFormat(
//            AudioFormat.Builder()
//                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
//                .setSampleRate(sampleRate)
//                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
//                .build()
//        )
//        .setBufferSizeInBytes(bufferSize)
//        .build()

    fun midiToFrequency(midiNote: Int): Double {
        return 440f * 2.0.pow((midiNote - 69) / 12.0)
    }

    fun playTone(frequency: Double, durationMs: Int) {

        audioTrack.play()

        val numSamples = durationMs * sampleRate / 1000
        val buffer = ShortArray(numSamples)

        for (i in buffer.indices) {
            val angle = 1.0 * PI * i * frequency / sampleRate
            buffer[i] = (sin(angle) * Short.MAX_VALUE).toInt().toShort()
        }

        audioTrack.write(buffer, 0, buffer.size)
    }

    fun stop() {
        audioTrack.stop()
//        audioTrack.release()
    }
}