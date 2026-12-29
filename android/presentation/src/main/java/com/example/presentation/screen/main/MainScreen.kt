package com.example.presentation.screen.main

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.example.core.designSystem.component.BottomSheetVariant
import com.example.core.designSystem.component.ButtonSize
import com.example.core.designSystem.component.ButtonVariant
import com.example.core.designSystem.component.DSBottomSheet
import com.example.core.designSystem.component.DSButton
import com.example.core.designSystem.component.DSDialog
import com.example.core.designSystem.component.DSScreen
import com.example.core.designSystem.component.DialogVariant
import com.example.core.designSystem.component.ScreenVariant
import com.example.core.designSystem.component.ScrollVariant
import com.example.core.designSystem.component.rememberDSSnackBarState
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun MainScreen(
    backStack: NavBackStack<NavKey>
) {
    val viewModel: MainViewModel = hiltViewModel()

    val snackBarState = rememberDSSnackBarState()

    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(2000.milliseconds)
        isVisible = true
//        delay(2000.milliseconds)
//        isVisible = false
//        delay(2000.milliseconds)
//        isVisible = true
    }

    DSBottomSheet(
        isVisible = isVisible,
        title = "hi",
        description = "ddd",
        confirmText = "yes",
        onConfirmClick = { isVisible = false },
        cancelText = "no",
        onCancelClick = { isVisible = false },
        onDismissRequest = { isVisible = false },

    )

    DSScreen(
        variant = ScreenVariant.ScrollColumn(
            scrollVariant = ScrollVariant.NONE
        ),
        snackBarState = snackBarState,
        padding = true,
        scrollContent = {

        }
    )
}