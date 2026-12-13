package org.aevora.agent.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** The brand colour (Novrin cobalt), the same as the launcher icon's background (res/values/ic_launcher_colors.xml). */
val AevoraBrand = Color(0xFF2F6FEB)

/** The Novrin ice-blue accent, the diagonal stroke in the launcher icon's N. */
val NovrinIce = Color(0xFF8BD6F3)

internal val LightColors = lightColorScheme(
    primary = AevoraBrand,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDAE2FF),
    onPrimaryContainer = Color(0xFF001848),
    inversePrimary = Color(0xFFB1C5FF),
    secondary = Color(0xFF00677F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = NovrinIce,
    onSecondaryContainer = Color(0xFF002530),
    tertiary = Color(0xFF00677F),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = NovrinIce,
    onTertiaryContainer = Color(0xFF002530),
    background = Color(0xFFFDFDFF),
    onBackground = Color(0xFF1A1B21),
    surface = Color(0xFFFDFDFF),
    onSurface = Color(0xFF1A1B21),
    surfaceVariant = Color(0xFFE1E2EF),
    onSurfaceVariant = Color(0xFF44464F),
    outline = Color(0xFF757780),
    outlineVariant = Color(0xFFC5C6D0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF4F4FB),
    surfaceContainer = Color(0xFFEEEEF5),
    surfaceContainerHigh = Color(0xFFE8E8F0),
    surfaceContainerHighest = Color(0xFFE2E2EA),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF7FA8F5),
    onPrimary = Color(0xFF002E6E),
    primaryContainer = Color(0xFF1F54C4),
    onPrimaryContainer = Color(0xFFDAE2FF),
    inversePrimary = AevoraBrand,
    secondary = NovrinIce,
    onSecondary = Color(0xFF003544),
    secondaryContainer = Color(0xFF004E60),
    onSecondaryContainer = Color(0xFFBDE9FF),
    tertiary = NovrinIce,
    onTertiary = Color(0xFF003544),
    tertiaryContainer = Color(0xFF004E60),
    onTertiaryContainer = Color(0xFFBDE9FF),
    background = Color(0xFF121318),
    onBackground = Color(0xFFE3E2E9),
    surface = Color(0xFF121318),
    onSurface = Color(0xFFE3E2E9),
    surfaceVariant = Color(0xFF44464F),
    onSurfaceVariant = Color(0xFFC5C6D0),
    outline = Color(0xFF8F909A),
    outlineVariant = Color(0xFF44464F),
    surfaceContainerLowest = Color(0xFF0D0E13),
    surfaceContainerLow = Color(0xFF1A1B21),
    surfaceContainer = Color(0xFF1E1F25),
    surfaceContainerHigh = Color(0xFF292A2F),
    surfaceContainerHighest = Color(0xFF34343A),
)

/**
 * Colours Material 3 has no role for: the brand bar at the top of each screen (dark in both modes,
 * so the system's light status-bar icons stay readable), and the green / amber status tone.
 * Red uses the colour scheme's error roles.
 */
@Immutable
data class AevoraExtraColors(
    val bar: Color,
    val onBar: Color,
    val onBarMuted: Color,
    val ok: Color,
    val onOk: Color,
    val warn: Color,
    val onWarn: Color,
    val warnContainer: Color,
    val onWarnContainer: Color,
)

internal val LightExtra = AevoraExtraColors(
    bar = AevoraBrand,
    onBar = Color(0xFFFFFFFF),
    onBarMuted = Color(0xFFF2F6FF),
    ok = Color(0xFF2E7D32),
    onOk = Color(0xFFFFFFFF),
    warn = Color(0xFFF9A825),
    onWarn = Color(0xFF3A2A00),
    warnContainer = Color(0xFFFFE7A8),
    onWarnContainer = Color(0xFF3A2A00),
)

internal val DarkExtra = AevoraExtraColors(
    bar = Color(0xFF16336E),
    onBar = Color(0xFFDAE2FF),
    onBarMuted = Color(0xFFB0C4F0),
    ok = Color(0xFF81C784),
    onOk = Color(0xFF0A3910),
    warn = Color(0xFFFFD54F),
    onWarn = Color(0xFF3A2A00),
    warnContainer = Color(0xFF574300),
    onWarnContainer = Color(0xFFFFE08A),
)
