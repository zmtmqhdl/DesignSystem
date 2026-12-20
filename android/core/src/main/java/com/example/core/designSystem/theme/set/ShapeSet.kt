package com.example.core.designSystem.theme.set

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape

@Immutable
data class BadgeShape(
    val xSmall: Shape,
    val small: Shape,
    val medium: Shape,
    val large: Shape
)

@Immutable
data class ButtonShape(
    val small: Shape,
    val medium: Shape,
    val large: Shape,
    val xLarge: Shape
)