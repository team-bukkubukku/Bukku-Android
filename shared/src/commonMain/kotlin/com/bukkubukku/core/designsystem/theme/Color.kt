package com.bukkubukku.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class BukkuColors(
    val bgDesktop: Color,
    val bgWindow: Color,
    val bgSunken: Color,
    val bgChrome: Color,
    val lineOutline: Color,
    val lineSoft: Color,
    val lineHilite: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textInverse: Color,
    val titleText: Color,
    val brandBlue: Color,
    val brandBlueSoft: Color,
    val brandPink: Color,
    val brandPinkSoft: Color,
    val brandYellow: Color,
    val brandYellowSoft: Color,
    val brandGreen: Color,
    val brandGreenSoft: Color,
    val stateDanger: Color,
    val windowTitle: Color,
    val windowTitleInactive: Color,
    val stageFloor: Color,
    val stageWall: Color,
    val stageCheck: Color,
    val gradientPrimary: Brush,
    val gradientGlass: Brush,
    val gradientDanger: Brush,
    val gradientScreen: Brush,
    val gradientScreenDressUp: Brush,
)

val defaultBukkuColors = BukkuColors(
    bgDesktop = Color(0xFFE8F1F8),
    bgWindow = Color(0xFFFFFFFF),
    bgSunken = Color(0xFFFBF9F5),
    bgChrome = Color(0xFFECE8E1),
    lineOutline = Color(0xFF2F2A2A),
    lineSoft = Color(0xFFCCD9E6),
    lineHilite = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF1C2433),
    textSecondary = Color(0xFF6B7789),
    textInverse = Color(0xFFFFFFFF),
    titleText = Color(0xFF2F2A2A),
    brandBlue = Color(0xFF2B86D8),
    brandBlueSoft = Color(0xFFDCEBFB),
    brandPink = Color(0xFFF0738F),
    brandPinkSoft = Color(0xFFFDE6EC),
    brandYellow = Color(0xFFFFCC33),
    brandYellowSoft = Color(0xFFFDF4D6),
    brandGreen = Color(0xFF33B373),
    brandGreenSoft = Color(0xFFE3F1E8),
    stateDanger = Color(0xFFD9534F),
    windowTitle = Color(0xFFF58E9A),
    windowTitleInactive = Color(0xFFD6D0C6),
    stageFloor = Color(0xFFEFE3CF),
    stageWall = Color(0xFFFBF3EC),
    stageCheck = Color(0xFFF3EEE6),
    gradientPrimary = Brush.verticalGradient(
        0f to Color(0xFF9AD5FB),
        0.5f to Color(0xFF4AA6EE),
        1f to Color(0xFF2B86D8),
    ),
    gradientGlass = Brush.verticalGradient(
        0f to Color(0xFFFFFFFF),
        1f to Color(0xFFE4EEF6),
    ),
    gradientDanger = Brush.verticalGradient(
        0f to Color(0xFFFFD1E0),
        0.5f to Color(0xFFF58CAD),
        1f to Color(0xFFE05C85),
    ),
    gradientScreen = Brush.verticalGradient(
        0f to Color(0xFFFFFFFF),
        1f to Color(0xFFE8F1F8),
    ),
    gradientScreenDressUp = Brush.verticalGradient(
        0f to Color(0xFFFAFCFE),
        1f to Color(0xFFE8F1F8),
    ),
)
