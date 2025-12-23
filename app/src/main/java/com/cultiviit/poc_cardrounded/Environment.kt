package com.cultiviit.poc_cardrounded

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalCardStyle = staticCompositionLocalOf {
    CardConfiguration()
}

@Composable
fun ProvideCardStyle(
    style: CardStyleType,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalCardStyle provides CardConfiguration(style)
    ) {
        content()
    }
}
