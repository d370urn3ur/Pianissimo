package the.autarch.pianissimo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import the.autarch.pianissimo.injection.LocalSoundBank
import the.autarch.pianissimo.ui.theme.PianissimoTheme

@Composable
fun PreviewWrapper(content: @Composable () -> Unit) {
    PianissimoTheme {
        CompositionLocalProvider(
            LocalSoundBank provides emptyMap(),
        ) {
            content()
        }
    }
}