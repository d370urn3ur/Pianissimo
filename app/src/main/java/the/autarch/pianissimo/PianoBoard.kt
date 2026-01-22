package the.autarch.pianissimo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.ParentDataModifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun PianoBoard(
    modifier: Modifier = Modifier,
    keyWidth: Dp = 88.dp,
    content: @Composable PianoBoardScope.() -> Unit
) {

    val density = LocalDensity.current

    Layout(
        content = { PianoBoardScope.content() },
        modifier,
    ) { measurables, constraints ->

        with(density) {

            val placeables = measurables.map { measurable ->
                val childConstraints = when (measurable.octavePos) {
                    in Note.whiteKeys -> {
                        // white key
                        constraints.copy(
                            minWidth = 0,
                            minHeight = 0,
                            maxWidth = keyWidth.toPx().toInt()
                        )
                    }

                    in Note.blackKeys -> {
                        // black key
                        constraints.copy(
                            minWidth = 0,
                            minHeight = 0,
                            maxWidth = (keyWidth * 0.75f).toPx().toInt(),
                            maxHeight = (constraints.maxHeight * 0.6).roundToInt()
                        )
                    }

                    else -> constraints
                }
                measurable.measure(childConstraints)
            }

            val wPlaceables = placeables.filterIndexed { idx, _ ->
                Note.whiteKeys.contains(measurables[idx].octavePos)
            }

            var bPlaceables = placeables
                .mapIndexed { idx, placeable ->
                    placeable to measurables[idx].octavePos
                }
                .filter { info -> Note.blackKeys.contains(info.second) }

            val myWidth = wPlaceables.sumOf { it.width }
            val wWidth = wPlaceables.first().width
            val bOffset = (bPlaceables.first().first.width.toFloat() / 2f).roundToInt()

            layout(myWidth, constraints.maxHeight) {

                var xPosition = 0

                // NOTE: use place() not placeRelative() to avoid RTL shenanigans

                // place white keys
                wPlaceables.forEach { placeable ->
                    placeable.place(x = xPosition, y = 0)
                    xPosition += placeable.width
                }

                // place black keys one octave at a time
                val octWidth = wWidth * 7
                var octOffset = 0

                var octPlacables = bPlaceables.take(5)
                bPlaceables = bPlaceables.drop(5)

                while (octPlacables.isNotEmpty()) {
                    octPlacables.forEach { info ->
                        val pos = info.second
                        val bX = when (pos) {
                            1 -> octOffset + wWidth - bOffset
                            4 -> octOffset + (wWidth * 3) - bOffset
                            6 -> octOffset + (wWidth * 4) - bOffset
                            9 -> octOffset + (wWidth * 6) - bOffset
                            11 -> octOffset + (wWidth * 7) - bOffset
                            else -> 0
                        }
                        info.first.place(x = bX, y = 0)
                    }
                    octOffset += octWidth
                    octPlacables = bPlaceables.take(5)
                    bPlaceables = bPlaceables.drop(5)
                }
            }
        }
    }
}

interface PianoBoardScope {
    @Stable
    fun Modifier.octavePos(octavePos: Int) = this.then(
        PianoBoardData(octavePos)
    )

    companion object: PianoBoardScope
}

private class PianoBoardData(val octavePos: Int): ParentDataModifier {

    override fun Density.modifyParentData(parentData: Any?) = this@PianoBoardData

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        val otherMod = other as? PianoBoardData ?: return false
        return octavePos == otherMod.octavePos
    }

    override fun hashCode(): Int {
        return octavePos.hashCode()
    }

    override fun toString(): String = "PianoBoardData(octavePos=$octavePos)"
}

private val Measurable.childData: PianoBoardData?
    get() = parentData as? PianoBoardData

private val Measurable.octavePos: Int
    get() = childData?.octavePos ?: 0