package com.example.core.designSystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.core.designSystem.core.DSPreview
import com.example.core.designSystem.theme.DSTheme
import com.example.core.designSystem.theme.scheme.ColorSet
import kotlinx.coroutines.launch

enum class BottomSheetVariant {
    CTA, DOUBLE_CTA
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DSBottomSheet(
    variant: BottomSheetVariant = BottomSheetVariant.CTA,
    isVisible: Boolean,
    title: String,
    description: String? = null,
    onDismissRequest: () -> Unit,
    confirmText: String,
    onConfirmClick: () -> Unit,
    cancelText: String? = null,
    onCancelClick: (() -> Unit)? = null,
    cancelButtonColorSet: ColorSet = DSTheme.color.red,
    shouldDismissOnBackPress: Boolean = false,
    shouldDismissOnClickOutside: Boolean = false,
) {
    val shape = DSTheme.shape.bottomSheet
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val scope = rememberCoroutineScope()
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(
            SheetValue.Hidden,
            SheetValue.Expanded
        )
    )
    val dismissWithAction = { action: () -> Unit ->
        scope.launch {
            sheetState.hide()
            action()
        }
    }

    if (isVisible) {
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            sheetState = sheetState,
            modifier = Modifier
                .padding(horizontal = DSTheme.dimension.dimension8)
                .padding(bottom = DSTheme.dimension.dimension8 + navigationBarPadding),
            shape = shape,
            dragHandle = {
                Column {
                    Spacer(Modifier.height(DSTheme.dimension.dimension12))

                    Box(
                        modifier = Modifier.size(width = 48.dp, height = 4.dp)
                            .background(
                                color = DSTheme.color.grey200,
                                shape = RoundedCornerShape(DSTheme.dimension.dimension5)
                            )
                    )
                }
            },
            contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
            properties = ModalBottomSheetProperties(
                shouldDismissOnBackPress = shouldDismissOnBackPress,
                shouldDismissOnClickOutside = shouldDismissOnClickOutside
            ),
            containerColor = DSTheme.color.background.background,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(DSTheme.dimension.dimension16)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = DSTheme.dimension.dimension6)
                ) {
                    DSText(
                        text = title,
                        style = DSTheme.typography.typography4.bold,
                    )

                    description?.let {
                        Spacer(Modifier.height(DSTheme.dimension.dimension8))
                        DSText(
                            text = it,
                            style = DSTheme.typography.typography6.medium,
                            color = DSTheme.color.text.sub
                        )
                    }

                    Spacer(Modifier.height(DSTheme.dimension.dimension20))
                }

                when (variant) {
                    BottomSheetVariant.CTA -> {
                        DSButton(
                            modifier = Modifier.fillMaxWidth(),
                            text = confirmText,
                            onClick = { dismissWithAction(onConfirmClick) },
                            colorSet = DSTheme.color.blue
                        )
                    }

                    BottomSheetVariant.DOUBLE_CTA -> {
                        val stackButtons = (cancelText != null && cancelText.length > 7) || confirmText.length > 7

                        if (stackButtons) {
                            DSButton(
                                text = confirmText,
                                onClick = onConfirmClick,
                                colorSet = DSTheme.color.blue,
                                size = ButtonSize.LARGE,
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (cancelText != null && onCancelClick != null) {
                                Spacer(Modifier.height(DSTheme.dimension.dimension8))
                                DSButton(
                                    text = cancelText,
                                    onClick = onCancelClick,
                                    colorSet = cancelButtonColorSet,
                                    variant = ButtonVariant.WEAK,
                                    size = ButtonSize.LARGE,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (cancelText != null && onCancelClick != null) {
                                    DSButton(
                                        text = cancelText,
                                        onClick = onCancelClick,
                                        colorSet = cancelButtonColorSet,
                                        variant = ButtonVariant.WEAK,
                                        size = ButtonSize.LARGE,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(Modifier.width(DSTheme.dimension.dimension8))
                                }
                                DSButton(
                                    text = confirmText,
                                    onClick = onConfirmClick,
                                    colorSet = DSTheme.color.blue,
                                    size = ButtonSize.LARGE,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@DSPreview
@Composable
fun BottomSheetPreview() {
    DSTheme {
        DSBottomSheet(
            variant = BottomSheetVariant.CTA,
            title = "title",
            description = "description",
            confirmText = "confirm",
            onConfirmClick = {},
            cancelText = "cancel",
            onDismissRequest = {},
            isVisible = true
        )
    }
}