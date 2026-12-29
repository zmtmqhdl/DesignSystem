package com.example.core.designSystem.theme.scheme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import com.example.core.designSystem.theme.set.BadgeShape
import com.example.core.designSystem.theme.set.ButtonShape
import com.example.core.designSystem.theme.token.ShapeToken

@Immutable
class ShapeScheme(
    val badge: BadgeShape,
    val button: ButtonShape,
    val box: Shape,
    val dialog: Shape,
    val snackBar: Shape,
    val textField: Shape,
    val bottomSheet: Shape,
    val dragHandle: Shape
)

val LocalShapes: ProvidableCompositionLocal<ShapeScheme> = staticCompositionLocalOf {
    error("LocalShape not provided")
}

val shapeScheme = ShapeScheme(
    badge = ShapeToken.badge,
    button = ShapeToken.button,
    box = ShapeToken.box,
    dialog = ShapeToken.dialog,
    snackBar = ShapeToken.snackBar,
    textField = ShapeToken.textField,
    bottomSheet = ShapeToken.bottomSheet,
    dragHandle = ShapeToken.dragHandle
)