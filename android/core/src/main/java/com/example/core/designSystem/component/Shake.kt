package com.example.core.designSystem.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Stable
class ShakeState internal constructor(
    private val scope: CoroutineScope,
) {
    private val offset = Animatable(0f)

    val offsetX: Float
        get() = offset.value

    fun shake() {
        scope.launch {
            offset.snapTo(0f)
            offset.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 350
                    0f at 0
                    (-3f) at 70
                    3f at 140
                    (-2f) at 210
                    1f at 280
                    0f at 350
                }
            )
        }
    }
}

@Composable
fun rememberShakeState(): ShakeState {
    val scope = rememberCoroutineScope()
    return remember(scope) { ShakeState(scope) }
}

fun Modifier.shake(state: ShakeState): Modifier =
    offset { IntOffset(x = state.offsetX.dp.roundToPx(), y = 0) }
