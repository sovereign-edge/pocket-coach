package com.sovereignedge.pocketcoach.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle

/*
 * The look: the Pocket family's atomic-age theme (see Atomic.kt) with Coach's signature coral.
 * Fixed brand colours; wallpaper (Material You) colours are not used.
 */

/** Whether the app should draw dark for [themeMode] ("system", "light" or "dark"). */
@Composable
fun isDarkTheme(themeMode: String): Boolean = when (themeMode) {
    "light" -> false
    "system" -> isSystemInDarkTheme()
    else -> true
}

@Composable
fun PocketCoachTheme(themeMode: String = "dark", content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = atomicColorScheme(isDarkTheme(themeMode), primary = AtomicAccent.Coral),
        typography = AtomicTypography,
        shapes = AtomicShapes,
        content = content,
    )
}

/** Section labels and column headers: small caps-style uppercase. */
@Composable
fun eyebrow(): TextStyle = MaterialTheme.typography.labelMedium
