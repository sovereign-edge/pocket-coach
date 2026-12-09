// Copyright 2026 Sovereign Edge Inc.
package com.sovereignedge.pocketcoach.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.DeviceFontFamilyName
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/*
 * The Pocket family look: atomic-age retro-futurism.
 * Cream "day" and deep-space teal "night" surfaces, one signature accent per app drawn from a shared
 * 1950s palette (teal, coral, mustard, avocado, cosmic blue), condensed bold headings with wide tracking,
 * and lopsided "Googie" corners. This file is identical in every Pocket app apart from the package line:
 * change it in one, copy it to the others.
 */

/** One family colour, with its light-theme and dark-theme roles. */
enum class AtomicAccent(
    val light: Color, val onLight: Color, val lightContainer: Color, val onLightContainer: Color,
    val dark: Color, val onDark: Color, val darkContainer: Color, val onDarkContainer: Color,
) {
    Teal(
        Color(0xFF1E7F7A), Color.White, Color(0xFFBFE8E2), Color(0xFF00302C),
        Color(0xFF6FD3C7), Color(0xFF00332F), Color(0xFF0F4A45), Color(0xFFBFF2EA),
    ),
    Coral(
        Color(0xFFB5442A), Color.White, Color(0xFFFFD8CB), Color(0xFF3D0E02),
        Color(0xFFFF9A7A), Color(0xFF4A1300), Color(0xFF6A2412), Color(0xFFFFD8CB),
    ),
    Mustard(
        Color(0xFF8A6000), Color.White, Color(0xFFFBE3A2), Color(0xFF2B1C00),
        Color(0xFFF2B630), Color(0xFF3A2700), Color(0xFF5A4100), Color(0xFFFFE6A6),
    ),
    Avocado(
        Color(0xFF4F6E1E), Color.White, Color(0xFFD6EBB0), Color(0xFF142000),
        Color(0xFFB0D47A), Color(0xFF1F3300), Color(0xFF364F12), Color(0xFFD6EBB0),
    ),
    Cosmic(
        Color(0xFF2E5C9E), Color.White, Color(0xFFD4E3FF), Color(0xFF001B3F),
        Color(0xFFA6C8FF), Color(0xFF00305F), Color(0xFF1D4577), Color(0xFFD4E3FF),
    );

    /** The colour to draw with on the current theme. */
    fun on(dark: Boolean): Color = if (dark) this.dark else light
}

/** Neutrals shared by the whole family. */
object AtomicNeutrals {
    val Cream = Color(0xFFF3EAD3)
    val Ink = Color(0xFF1F2A2C)
    val Space = Color(0xFF0F1E24)
}

/** The colour scheme for one app: [primary] is its signature accent, the other two support it. */
fun atomicColorScheme(
    dark: Boolean,
    primary: AtomicAccent,
    secondary: AtomicAccent = if (primary == AtomicAccent.Mustard) AtomicAccent.Teal else AtomicAccent.Mustard,
    tertiary: AtomicAccent = if (primary == AtomicAccent.Coral) AtomicAccent.Teal else AtomicAccent.Coral,
): ColorScheme = if (dark) {
    darkColorScheme(
        primary = primary.dark, onPrimary = primary.onDark,
        primaryContainer = primary.darkContainer, onPrimaryContainer = primary.onDarkContainer,
        secondary = secondary.dark, onSecondary = secondary.onDark,
        secondaryContainer = secondary.darkContainer, onSecondaryContainer = secondary.onDarkContainer,
        tertiary = tertiary.dark, onTertiary = tertiary.onDark,
        tertiaryContainer = tertiary.darkContainer, onTertiaryContainer = tertiary.onDarkContainer,
        background = AtomicNeutrals.Space, onBackground = AtomicNeutrals.Cream,
        surface = AtomicNeutrals.Space, onSurface = AtomicNeutrals.Cream,
        surfaceVariant = Color(0xFF223840), onSurfaceVariant = Color(0xFFB9B29C),
        surfaceContainerLowest = Color(0xFF0A161B),
        surfaceContainerLow = Color(0xFF13252C),
        surfaceContainer = Color(0xFF182C34),
        surfaceContainerHigh = Color(0xFF1E343D),
        surfaceContainerHighest = Color(0xFF253D47),
        surfaceBright = Color(0xFF2C4650),
        surfaceDim = AtomicNeutrals.Space,
        inverseSurface = AtomicNeutrals.Cream, inverseOnSurface = AtomicNeutrals.Ink,
        inversePrimary = primary.light,
        outline = Color(0xFF6E7A72), outlineVariant = Color(0xFF2E444C),
        error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    )
} else {
    lightColorScheme(
        primary = primary.light, onPrimary = primary.onLight,
        primaryContainer = primary.lightContainer, onPrimaryContainer = primary.onLightContainer,
        secondary = secondary.light, onSecondary = secondary.onLight,
        secondaryContainer = secondary.lightContainer, onSecondaryContainer = secondary.onLightContainer,
        tertiary = tertiary.light, onTertiary = tertiary.onLight,
        tertiaryContainer = tertiary.lightContainer, onTertiaryContainer = tertiary.onLightContainer,
        background = AtomicNeutrals.Cream, onBackground = AtomicNeutrals.Ink,
        surface = AtomicNeutrals.Cream, onSurface = AtomicNeutrals.Ink,
        surfaceVariant = Color(0xFFE6D9BA), onSurfaceVariant = Color(0xFF5A5446),
        surfaceContainerLowest = Color(0xFFFFF9EC),
        surfaceContainerLow = Color(0xFFF8F0DC),
        surfaceContainer = Color(0xFFEFE4C8),
        surfaceContainerHigh = Color(0xFFE9DCBD),
        surfaceContainerHighest = Color(0xFFE2D3B0),
        surfaceBright = Color(0xFFFFF9EC),
        surfaceDim = Color(0xFFDCCDA8),
        inverseSurface = AtomicNeutrals.Ink, inverseOnSurface = AtomicNeutrals.Cream,
        inversePrimary = primary.dark,
        outline = Color(0xFF8C7F63), outlineVariant = Color(0xFFD6C8A6),
        error = Color(0xFFB3261E), onError = Color.White,
        errorContainer = Color(0xFFF9DEDC), onErrorContainer = Color(0xFF410E0B),
    )
}

/** Roboto Condensed ships on every Android device; no font files needed. */
val AtomicCondensed = FontFamily(
    Font(DeviceFontFamilyName("sans-serif-condensed"), FontWeight.Normal),
    Font(DeviceFontFamilyName("sans-serif-condensed"), FontWeight.Bold),
)

private val base = Typography()

/** Condensed bold headings with space-age tracking; body text stays plain Roboto for reading. */
val AtomicTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
    displayMedium = base.displayMedium.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
    displaySmall = base.displaySmall.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
    headlineLarge = base.headlineLarge.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
    headlineMedium = base.headlineMedium.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
    headlineSmall = base.headlineSmall.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
    titleLarge = base.titleLarge.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, fontSize = 24.sp, letterSpacing = 0.8.sp),
    titleMedium = base.titleMedium.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, fontSize = 19.sp, letterSpacing = 0.4.sp),
    titleSmall = base.titleSmall.copy(fontFamily = AtomicCondensed, fontWeight = FontWeight.Bold, fontSize = 15.sp, letterSpacing = 1.6.sp),
    labelLarge = base.labelLarge.copy(fontWeight = FontWeight.SemiBold, letterSpacing = 0.8.sp),
    labelMedium = base.labelMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = 1.2.sp),
    labelSmall = base.labelSmall.copy(fontWeight = FontWeight.Medium, letterSpacing = 1.2.sp),
)

/** Googie corners: two generous, two tight, like a boomerang coffee table. */
private fun googie(big: Int, small: Int) =
    RoundedCornerShape(topStart = big.dp, topEnd = small.dp, bottomEnd = big.dp, bottomStart = small.dp)

val AtomicShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = googie(10, 3),
    medium = googie(18, 4),
    large = googie(24, 6),
    extraLarge = googie(32, 8),
)

/** The atomic starburst: [points] long rays alternating with short ones. Decoration only. */
@Composable
fun Starburst(modifier: Modifier = Modifier, color: Color, points: Int = 8, innerRatio: Float = 0.38f) {
    Canvas(modifier) {
        val r = min(size.width, size.height) / 2f
        val c = Offset(size.width / 2f, size.height / 2f)
        val path = Path()
        val steps = points * 2
        for (i in 0 until steps) {
            val radius = if (i % 2 == 0) r else r * innerRatio
            val a = (i * PI / points - PI / 2).toFloat()
            val x = c.x + radius * cos(a)
            val y = c.y + radius * sin(a)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        drawPath(path, color)
    }
}
