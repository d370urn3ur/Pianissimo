package the.autarch.pianissimo

import androidx.annotation.RawRes

data class Note(
    val octave: Int,
    val octavePos: Int,
    val letter: String,
    val sol: String,
    @param:RawRes val soundRef: Int
) {

    val label: String
        get() = letter.uppercase() + "$octave"

    companion object {

        // NOTE: octave positions
        val whiteKeys = listOf(0, 2, 3, 5, 7, 8, 10)
        val blackKeys = listOf(1, 4, 6, 9, 11)

        val notes = listOf(
            Note(0, 0, "A", "La", R.raw.a0),
            Note(0, 1, "A#", "La#", R.raw.as0),
            Note(0, 2, "B", "Si", R.raw.b0),
            Note(1, 3, "C", "Do", R.raw.c1),
            Note(1, 4, "C#", "Do#", R.raw.cs1),
            Note(1, 5, "D", "Re", R.raw.d1),
            Note(1, 6, "D#", "Re#", R.raw.ds1),
            Note(1, 7, "E", "Mi", R.raw.e1),
            Note(1, 8, "F", "Fa", R.raw.f1),
            Note(1, 9, "F#", "Fa#", R.raw.fs1),
            Note(1, 10, "G", "Sol", R.raw.g1),
            Note(1, 11, "G#", "Sol#", R.raw.gs1),
            Note(1, 0, "A", "La", R.raw.a1),
            Note(1, 1, "A#", "La#", R.raw.as1),
            Note(1, 2, "B", "Si", R.raw.b1),
            Note(2, 3, "C", "Do", R.raw.c2),
            Note(2, 4, "C#", "Do#", R.raw.cs2),
            Note(2, 5, "D", "Re", R.raw.d2),
            Note(2, 6, "D#", "Re#", R.raw.ds2),
            Note(2, 7, "E", "Mi", R.raw.e2),
            Note(2, 8, "F", "Fa", R.raw.f2),
            Note(2, 9, "F#", "Fa#", R.raw.fs2),
            Note(2, 10, "G", "Sol", R.raw.g2),
            Note(2, 11, "G#", "Sol#", R.raw.gs2),
            Note(2, 0, "A", "La", R.raw.a2),
            Note(2, 1, "A#", "La#", R.raw.as2),
            Note(2, 2, "B", "Si", R.raw.b2),
            Note(3, 3, "C", "Do", R.raw.c3),
            Note(3, 4, "C#", "Do#", R.raw.cs3),
            Note(3, 5, "D", "Re", R.raw.d3),
            Note(3, 6, "D#", "Re#", R.raw.ds3),
            Note(3, 7, "E", "Mi", R.raw.e3),
            Note(3, 8, "F", "Fa", R.raw.f3),
            Note(3, 9, "F#", "Fa#", R.raw.fs3),
            Note(3, 10, "G", "Sol", R.raw.g3),
            Note(3, 11, "G#", "Sol#", R.raw.gs3),
            Note(3, 0, "A", "La", R.raw.a3),
            Note(3, 1, "A#", "La#", R.raw.as3),
            Note(3, 2, "B", "Si", R.raw.b3),
            Note(4, 3, "C", "Do", R.raw.c4),
            Note(4, 4, "C#", "Do#", R.raw.cs4),
            Note(4, 5, "D", "Re", R.raw.d4),
            Note(4, 6, "D#", "Re#", R.raw.ds4),
            Note(4, 7, "E", "Mi", R.raw.e4),
            Note(4, 8, "F", "Fa", R.raw.f4),
            Note(4, 9, "F#", "Fa#", R.raw.fs4),
            Note(4, 10, "G", "Sol", R.raw.g4),
            Note(4, 11, "G#", "Sol#", R.raw.gs4),
            Note(4, 0, "A", "La", R.raw.a4),
            Note(4, 1, "A#", "La#", R.raw.as4),
            Note(4, 2, "B", "Si", R.raw.b4),
            Note(5, 3, "C", "Do", R.raw.c5),
            Note(5, 4, "C#", "Do#", R.raw.cs5),
            Note(5, 5, "D", "Re", R.raw.d5),
            Note(5, 6, "D#", "Re#", R.raw.ds5),
            Note(5, 7, "E", "Mi", R.raw.e5),
            Note(5, 8, "F", "Fa", R.raw.f5),
            Note(5, 9, "F#", "Fa#", R.raw.fs5),
            Note(5, 10, "G", "Sol", R.raw.g5),
            Note(5, 11, "G#", "Sol#", R.raw.gs5),
            Note(5, 0, "A", "La", R.raw.a5),
            Note(5, 1, "A#", "La#", R.raw.as5),
            Note(5, 2, "B", "Si", R.raw.b5),
            Note(6, 3, "C", "Do", R.raw.c6),
            Note(6, 4, "C#", "Do#", R.raw.cs6),
            Note(6, 5, "D", "Re", R.raw.d6),
            Note(6, 6, "D#", "Re#", R.raw.ds6),
            Note(6, 7, "E", "Mi", R.raw.e6),
            Note(6, 8, "F", "Fa", R.raw.f6),
            Note(6, 9, "F#", "Fa#", R.raw.fs6),
            Note(6, 10, "G", "Sol", R.raw.g6),
            Note(6, 11, "G#", "Sol#", R.raw.gs6),
            Note(6, 0, "A", "La", R.raw.a6),
            Note(6, 1, "A#", "La#", R.raw.as6),
            Note(6, 2, "B", "Si", R.raw.b6),
            Note(7, 3, "C", "Do", R.raw.c7),
            Note(7, 4, "C#", "Do#", R.raw.cs7),
            Note(7, 5, "D", "Re", R.raw.d7),
            Note(7, 6, "D#", "Re#", R.raw.ds7),
            Note(7, 7, "E", "Mi", R.raw.e7),
            Note(7, 8, "F", "Fa", R.raw.f7),
            Note(7, 9, "F#", "Fa#", R.raw.fs7),
            Note(7, 10, "G", "Sol", R.raw.g7),
            Note(7, 11, "G#", "Sol#", R.raw.gs7),
            Note(7, 0, "A", "La", R.raw.a7),
            Note(7, 1, "A#", "La#", R.raw.as7),
            Note(7, 2, "B", "Si", R.raw.b7),
            Note(8, 3, "C", "Do", R.raw.c8)
        )
    }

    override fun toString(): String {
        return "Note(ocatve=$octave, octavePos=$octavePos, letter='$letter', sol='$sol', soundRef=$soundRef)"
    }
}
