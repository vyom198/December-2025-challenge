package com.vs.wintermagicseries.WinterGreetingEditor

import androidx.compose.ui.text.input.TextFieldValue

sealed interface WinterGreetingAction {
    data class onValueChange(val value: TextFieldValue) : WinterGreetingAction
    data object onReset : WinterGreetingAction
    data object toggleBold : WinterGreetingAction
    data object toggleItalic : WinterGreetingAction
    data object toggleUnderline : WinterGreetingAction
}