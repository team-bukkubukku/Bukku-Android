package com.bukkubukku.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

@Immutable
data class BukkuShadow(
    val drop: Shadow,
    val inner: Shadow,
)

@Immutable
data class BukkuShadows(
    val shadowButtonPrimary: BukkuShadow,
    val shadowButtonGlass: BukkuShadow,
    val shadowButtonDanger: BukkuShadow,
)

val defaultBukkuShadows = BukkuShadows(
    shadowButtonPrimary = BukkuShadow(
        drop = Shadow(radius = 12.dp, color = Color(0x471F6FBF), offset = DpOffset(0.dp, 4.dp)),
        inner = Shadow(radius = 0.dp, color = Color(0xE6FFFFFF), offset = DpOffset(0.dp, 1.dp)),
    ),
    shadowButtonGlass = BukkuShadow(
        drop = Shadow(radius = 8.dp, color = Color(0x1F2B4A66), offset = DpOffset(0.dp, 3.dp)),
        inner = Shadow(radius = 0.dp, color = Color(0xFFFFFFFF), offset = DpOffset(0.dp, 1.dp)),
    ),
    shadowButtonDanger = BukkuShadow(
        drop = Shadow(radius = 10.dp, color = Color(0x40CC4073), offset = DpOffset(0.dp, 4.dp)),
        inner = Shadow(radius = 0.dp, color = Color(0xE6FFFFFF), offset = DpOffset(0.dp, 1.dp)),
    ),
)
