package com.vs.wintermagicseries.WinterGreetingEditor

import android.util.Log
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.withStyle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class WinterGreetingViewModel : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(WinterGreetingState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = WinterGreetingState()
        )

    fun onAction(action: WinterGreetingAction) {
        when (action) {
            WinterGreetingAction.onReset -> {
                _state.update {
                        WinterGreetingState()

                }
            }

            is WinterGreetingAction.onValueChange -> {
                _state.update {
                    it.copy(
                       textFieldValue = action.value
                    )
                }
            }

            WinterGreetingAction.toggleBold -> {
                _state.update { currentState ->
                    val selection = currentState.textFieldValue.selection
                    val fontWeight = if (currentState.isBold) FontWeight.Normal else FontWeight.Bold

                    if (selection.length > 0) {
                        val annotatedString = buildAnnotatedString {
                            append(currentState.textFieldValue.text)
                            addStyle(
                                style = SpanStyle(fontWeight = fontWeight),
                                start = selection.start,
                                end = selection.end
                            )
                        }
                        currentState.copy(
                            textFieldValue = currentState.textFieldValue.copy(annotatedString = annotatedString),
                            isBold = !currentState.isBold
                        )
                    } else {
                      Log.d("TAG", "toggleBold: "+currentState.textFieldValue.composition?.end.toString())
                        val annotatedString = buildAnnotatedString {
                            append(currentState.textFieldValue.text)


                        }
                        currentState.copy(
                            textFieldValue = currentState.textFieldValue.copy(annotatedString = annotatedString),
                            isBold = !currentState.isBold
                        )
                    }
                }
            }


            WinterGreetingAction.toggleItalic -> TODO()
            WinterGreetingAction.toggleUnderline -> TODO()
        }
    }

}