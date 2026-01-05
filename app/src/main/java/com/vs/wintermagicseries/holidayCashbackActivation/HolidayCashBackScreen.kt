package com.vs.wintermagicseries.holidayCashbackActivation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.ui.theme.AppColors
import com.vs.wintermagicseries.ui.theme.titleforholidayCashback
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun HolidayCashBackScreen() {
    val scope = rememberCoroutineScope()
    var isActivating by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    var cardNumber by remember { mutableStateOf("") }
    var notValid by remember { mutableStateOf(false) }
    var isActivated by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState,
            modifier = Modifier.padding(bottom = 120.dp, start = 12.dp, end = 12.dp).border(
                width = 1.dp,
                color = Color(0xff159302),
                shape = RoundedCornerShape(12.dp)
            ).clip(
                shape = RoundedCornerShape(12.dp)
            ),
            snackbar = {
                Snackbar(
                    containerColor = AppColors.floralWhite,
                    action = {
                        Column(
                            modifier = Modifier.height(44.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Icon(imageVector = Icons.Default.Close,
                                modifier = Modifier.size(20.dp),contentDescription = null,
                                tint = Color(0xFF05133E) )
                        }

                    },
                    content = {
                        Row (verticalAlignment = Alignment.CenterVertically){
                            Icon(painter = painterResource(R.drawable.checkmark_circle_1),
                                tint = Color.Unspecified,
                                contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = it.visuals.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = AppColors.darkBrown)
                        }

                    }
                )
            })
        }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = AppColors.floralWhite
                )
                .padding(paddingValues)
                .padding(horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))
            Image(
                painter = painterResource(id = R.drawable.credit_card),
                modifier = Modifier
                    .width(380.dp)
                    .height(
                        237.dp
                    ),
                contentDescription = null,
                contentScale = ContentScale.Fit

            )
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = stringResource(R.string.link_your_card_to_activate_holiday_cashback_bonuses),
                style = MaterialTheme.typography.titleforholidayCashback,
                color = AppColors.darkBrown,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = cardNumber,
                onValueChange = { newText ->
                    val filtered = newText.filter { it.isDigit() }

                    if (filtered.length == 16) {
                        notValid = checkLuhn(filtered)
                        focusManager.clearFocus()
                    }
                    cardNumber = filtered

                },
                visualTransformation = { string ->
                    creditCard(string)
                },
                placeholder = {
                    Text(

                        text = "XXXX XXXX XXXX XXXX",
                        color = AppColors.warmGray,
                        style = MaterialTheme.typography.bodySmall

                    )
                },
                leadingIcon = {
                    if (cardNumber.isNotEmpty()) {
                        when (cardNumber.first()) {
                            '4' -> {
                                Icon(
                                    painter = painterResource(id = R.drawable.visa),
                                    contentDescription = null,
                                    tint = Color.Unspecified
                                )
                            }

                            else -> {
                                Icon(
                                    painter = painterResource(id = R.drawable.mastercard),
                                    contentDescription = null,
                                    tint = Color.Unspecified
                                )
                            }
                        }

                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.mastercard),
                            contentDescription = null,
                            tint = Color.Unspecified
                        )
                    }


                },
                trailingIcon = {
                    if (cardNumber.isNotEmpty()) {
                        Icon(
                            imageVector = Icons.Default.Close, contentDescription = null,
                            tint = AppColors.darkBrown,
                            modifier = Modifier.clickable {
                                cardNumber = ""
                                notValid = false
                            }
                        )
                    }


                },
                supportingText = {
                    if (notValid) {
                        Text(text = "Invalid Card Number", color = Color.Red)
                    } else {
                        Text(text = "")
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = if (notValid) {
                        Color.Red
                    } else {
                        AppColors.lightOrange
                    },
                    unfocusedBorderColor = AppColors.lightSalmon,
                    focusedTextColor = AppColors.darkBrown,
                    unfocusedTextColor = AppColors.darkBrown


                    )

            )
            Spacer(modifier = Modifier.height(270.dp))
            Button(
                onClick = {
                    if (!isActivated && !notValid) {
                        scope.launch {
                            isActivating = true
                            delay(2000)
                            isActivating = false
                            isActivated = true
                           snackbarHostState.showSnackbar(
                               message = "Holiday Cashback Activated!",
                               duration = SnackbarDuration.Short
                           )
                        }


                    } else {
                        // Reset everything when "Done" is clicked
                        cardNumber = ""
                        notValid = false
                        isActivated = false
                        isActivating = false
                    }
                }, enabled = (!isActivating && !notValid && cardNumber.length == 16) || isActivated ,
                modifier = Modifier.fillMaxWidth().height(
                    44.dp
                ),
                shape = RoundedCornerShape(20),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.burntSienna,
                    disabledContainerColor = AppColors.lightSalmon
                )
            ) {
                if (isActivating) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = AppColors.burntSienna,
                        trackColor =Color.White,
                        strokeWidth = 2.dp,


                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Activating...", style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                } else if (isActivated) {
                    Text(
                        text = "Done",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )

                } else {
                    Text(
                        text = "Activate",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }

            }


        }
    }
}
//@Preview
//@Composable
//private fun HolidayCashBackScreenPreview() {
//    HolidayCashBackScreen()
//}