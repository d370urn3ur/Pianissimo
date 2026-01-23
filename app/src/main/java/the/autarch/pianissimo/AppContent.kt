package the.autarch.pianissimo

import android.bluetooth.BluetoothClass.Device
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import the.autarch.pianissimo.ui.theme.AppFont
import the.autarch.pianissimo.ui.theme.PianissimoTheme
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppContent() {

    val scrollState = rememberScrollState()
    val sliderState = remember { SliderState(50f, valueRange = 0f..100f) }
    val interactionSource = remember { MutableInteractionSource() }
    var keyWidth by remember { mutableStateOf(88.dp) }
    var displayMode by remember { mutableStateOf(DisplayMode.LETTER) }

    val nextDisplayMode: (DisplayMode) -> DisplayMode = { current ->
        when (current) {
            DisplayMode.NONE -> DisplayMode.LETTER
            DisplayMode.LETTER -> DisplayMode.LETTER_WITH_OCTAVE
            DisplayMode.LETTER_WITH_OCTAVE -> DisplayMode.SOLMIZATION
            DisplayMode.SOLMIZATION -> DisplayMode.SOLMIZATION_WITH_OCTAVE
            DisplayMode.SOLMIZATION_WITH_OCTAVE -> DisplayMode.NONE
        }
    }

    LaunchedEffect(sliderState.value) {
        val percentOffset = sliderState.value / 100f
        val scrollSize = scrollState.maxValue
        scrollState.scrollTo((scrollSize * percentOffset).roundToInt())
    }

    PianissimoTheme {

        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->

            Column(
                Modifier.padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                Row(
                    Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        "Pianissimo",
                        style = AppFont.logo
                    )

                    FilledIconButton({ displayMode = nextDisplayMode(displayMode) }) {
                        Text(displayMode.title)
                    }

                    Slider(
                        sliderState,
                        Modifier.weight(1f),
                        interactionSource = interactionSource,
                        thumb = { _ ->
                            Image(
                                painterResource(R.drawable.img_keyboard_slider_thumb),
                                contentDescription = null,
                                Modifier.height(48.dp)
                            )
                        },
                        track = { _ ->
                            Image(
                                painterResource(R.drawable.img_keyboard_layout),
                                contentDescription = null,
                                Modifier.height(32.dp),
                                contentScale = ContentScale.FillWidth
                            )
                        }
                    )

                    FilledIconButton(
                        { keyWidth -= 10.dp },
                    ) {
                        Icon(painterResource(R.drawable.ic_remove), null)
                    }

                    FilledIconButton({ keyWidth -= 10.dp }) {
                        Icon(painterResource(R.drawable.ic_add), null)
                    }
                }

                Row(
                    Modifier.horizontalScroll(scrollState, false)
                ) {
                    PianoBoard(
                        keyWidth = keyWidth,
                    ) {
                        for (note in Note.notes) {
                            PianoKey(
                                note,
                                Modifier.octavePos(note.octavePos),
                                displayMode
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(heightDp = 420, widthDp = 960)
@Composable
fun PreviewAppContent() {
    PreviewWrapper {
        AppContent()
    }
}