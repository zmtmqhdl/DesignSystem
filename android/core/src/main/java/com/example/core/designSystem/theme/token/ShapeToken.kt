package com.example.core.designSystem.theme.token

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import com.example.core.designSystem.theme.set.BadgeShape
import com.example.core.designSystem.theme.set.ButtonShape

@Immutable
object ShapeToken {
    val badge = BadgeShape(
        xSmall = RoundedCornerShape(DimensionToken.dimension4),
        small = RoundedCornerShape(DimensionToken.dimension6),
        medium = RoundedCornerShape(DimensionToken.dimension8),
        large = RoundedCornerShape(DimensionToken.dimension10),
    )
    val button = ButtonShape(
        small = RoundedCornerShape(DimensionToken.dimension8),
        medium = RoundedCornerShape(DimensionToken.dimension10),
        large = RoundedCornerShape(DimensionToken.dimension14),
        xLarge = RoundedCornerShape(DimensionToken.dimension16),
    )
    val box = RoundedCornerShape(DimensionToken.dimension8)
    val dialog = RoundedCornerShape(DimensionToken.dimension8)
    val snackBar = RoundedCornerShape(DimensionToken.dimension8)
    val textField = RoundedCornerShape(DimensionToken.dimension16)
    val bottomSheet = RoundedCornerShape(DimensionToken.dimension28)
    val dragHandle = RoundedCornerShape(DimensionToken.dimension28)
}