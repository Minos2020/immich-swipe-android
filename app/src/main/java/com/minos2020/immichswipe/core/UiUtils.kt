package com.minos2020.immichswipe.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.minos2020.immichswipe.R
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Retourne la couleur Compose correspondant au nom de couleur Immich.
 */
fun getAvatarColor(colorName: String?): Color {
    return when (colorName?.lowercase()) {
        "primary" -> Color(0xFFadcbfa)
        "pink" -> Color(0xFFE91E63)
        "red" -> Color(0xFFF44336)
        "yellow" -> Color(0xFFFFEB3B)
        "blue" -> Color(0xFF2196F3)
        "green" -> Color(0xFF4CAF50)
        "purple" -> Color(0xFF9C27B0)
        "orange" -> Color(0xFFFF9800)
        "gray", "grey" -> Color(0xFF9E9E9E)
        "amber" -> Color(0xFFFFC107)
        "cyan" -> Color(0xFF00BCD4)
        "indigo" -> Color(0xFF3F51B5)
        "lime" -> Color(0xFFCDDC39)
        "teal" -> Color(0xFF009688)
        else -> Color(0xFF9C27B0) // Valeur par défaut (violet)
    }
}

/**
 * Formate un multiplicateur de vitesse de lecture pour l'affichage :
 * 3.0 -> "3", 1.5 -> "1.5", 1.25 -> "1.25".
 */
fun formatSpeedMultiplier(speed: Float): String {
    val rounded = speed.roundToInt()
    return if (abs(speed - rounded) < 0.001f) {
        rounded.toString()
    } else {
        String.format(Locale.US, "%.2f", speed).trimEnd('0').trimEnd('.')
    }
}

/**
 * Formate une taille en octets en une chaîne lisible (KB, MB, GB).
 */
@Composable
fun formatSize(bytes: Long): String {
    val kb = bytes / 1024.0
    val mb = kb / 1024.0
    val gb = mb / 1024.0
    
    return when {
        gb >= 1.0 -> stringResource(R.string.size_unit_gb, gb)
        mb >= 1.0 -> stringResource(R.string.size_unit_mb, mb)
        else -> stringResource(R.string.size_unit_kb, kb)
    }
}
