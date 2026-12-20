package com.example.core.designSystem.theme.set

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class BackgroundColorSet(
    val background: Color,
    val loading: Color,
    val loadingBackground: Color
)

@Immutable
data class ColorSet(
    val mainBackground: Color,
    val main: Color,
    val subBackground: Color,
    val sub: Color
)

@Immutable
data class NavigationBarColorSet(
    val background: Color,
    val outline: Color,
    val selectedIcon: Color,
    val unselectedIcon: Color,
    val selectedText: Color,
    val unselectedText: Color,
)

@Immutable
data class SkeletonColorSet(
    val background: Color,
    val highlight: Color
)

@Immutable
data class TextColorSet(
    val main: Color,
    val sub: Color,
)

@Immutable
data class TextFieldColorSet(
    val main: Color,
    val disabled: Color,
    val error: Color,
    val container: Color,
    val icon: Color,
    val placeholder: Color
)
