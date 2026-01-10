package com.vs.wintermagicseries.holidayGiftOrder

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarVisuals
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.holidayGiftOrder.components.Banner
import com.vs.wintermagicseries.ui.theme.ButtonPrimaryDisable
import com.vs.wintermagicseries.ui.theme.LinearBlue
import com.vs.wintermagicseries.ui.theme.SurfaceBG
import com.vs.wintermagicseries.ui.theme.TextPrimaryDark
import com.vs.wintermagicseries.ui.theme.TextSecondary
import com.vs.wintermagicseries.ui.theme.WinterMagicSeriesTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FestiveOrderForm() {
    val context = LocalContext.current
    val designBitmap = context.getDrawable(R.drawable.bottom_design)?.toBitmap()?.asImageBitmap()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var expanded by remember { mutableStateOf(false) }
    val items = listOf("🍫 Chocolate", "🧸 Teddy Bear", "🧣 Scarf", "📖 Book")
    val radioOptions = listOf("Sleigh Express", "Reindeer Mail", "Chimney Drop")
    var selectedOption by remember { mutableStateOf(radioOptions[0]) }
    var selectedText by remember { mutableStateOf(items[0]) }
    var enableButton1 by remember { mutableStateOf(false) }
    var enableButton2 by remember { mutableStateOf(false) }
    Scaffold(modifier = Modifier.fillMaxSize(),
         snackbarHost = {
             SnackbarHost(hostState = snackbarHostState,
                 modifier = Modifier.padding(bottom = 120.dp, start = 12.dp, end = 12.dp),
                 snackbar = {
                     Snackbar(
                         containerColor = Color.White,
                         action = {
                             Column(
                                 modifier = Modifier.height(44.dp),
                               verticalArrangement = Arrangement.Center,
                                 horizontalAlignment = Alignment.CenterHorizontally
                             ) {

                                 Icon(imageVector = Icons.Default.Close,
                                     modifier = Modifier.size(20.dp),contentDescription = null,
                                     tint =MaterialTheme.colorScheme.onSecondary )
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
                                     color = MaterialTheme.colorScheme.onSecondary)
                             }

                         }
                     )
                 })
         }){ paddingValues ->

        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).background(
            color = MaterialTheme.colorScheme.surface
        ).drawBehind {
            designBitmap?.let {
                drawImage(
                    image = it,
                      dstOffset = IntOffset(x = 3, y = size.height.toInt() - it.height ) ,

                    )
            }
        }.padding(
           horizontal = 12.dp
        )) {
            Spacer(modifier = Modifier.height(28.dp))
            Banner()
            Spacer(modifier = Modifier.height(18.dp))
            Column(
                modifier = Modifier.height(90.dp).border(
                    width = 1.dp,
                    brush = LinearBlue,
                    shape = RoundedCornerShape(12.dp)
                ).background(
                    color = Color.White ,
                    shape = RoundedCornerShape(12.dp)
                )
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Gift Type *", style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )

                    Icon(
                        painter = painterResource(id = if(expanded){
                            R.drawable.arrow_up
                        }else{
                            R.drawable.arrow_down
                        }),
                        tint = TextPrimaryDark,
                        contentDescription = null,
                        modifier = Modifier.clickable{
                            expanded = !expanded
                        }
                    )
                }

                Text(
                    modifier = Modifier.padding(horizontal = 12.dp,),
                    text = selectedText, style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(19.dp))
                BoxWithConstraints {
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier
                            .width(maxWidth).background(
                                color = MaterialTheme.colorScheme.background,
                            ),
                          offset = DpOffset(y = 2.dp , x = 0.dp),
                          border = BorderStroke(
                              width = 1.dp,
                              brush = LinearBlue
                          ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        items.forEach { item ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = item,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                },
                                onClick = {
                                    selectedText = item
                                    expanded = false
                                    enableButton1 = true

                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }

                    }

                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.height(174.dp).fillMaxWidth().border(
                    width = 1.dp,
                    brush = LinearBlue,
                    shape = RoundedCornerShape(12.dp)
                ).background(
                    color = MaterialTheme.colorScheme.background,
                            shape = RoundedCornerShape(12.dp)
                ).padding(horizontal = 12.dp, vertical = 14.dp).selectableGroup()
            ) {
                Text(
                    text = "Delivery Method *", style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                radioOptions.forEach { text ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(36.dp)
                            .selectable(
                                selected = (text == selectedOption),
                                onClick = {
                                    selectedOption = text
                                    enableButton2= true
                                },
                                role = Role.RadioButton
                            )
                            ,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.height(5.dp))
                        RadioButton(
                            colors = RadioButtonColors(
                                unselectedColor = ButtonPrimaryDisable,
                                selectedColor = MaterialTheme.colorScheme.primary,
                                disabledSelectedColor = ButtonPrimaryDisable,
                                disabledUnselectedColor = ButtonPrimaryDisable,


                            ),
                            selected = (text == selectedOption),
                            onClick = null,
                              modifier = Modifier.size(
                                  if(text ==selectedText){
                                      24.dp
                                  }else{
                                      30.dp
                                  }
                              )
                            )
                           Text(
                            text = text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.height(126.dp).fillMaxWidth().border(
                    width = 1.dp,
                    brush = LinearBlue,
                    shape = RoundedCornerShape(12.dp)
                ).background(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp)
                ).padding(horizontal = 8.dp, vertical = 14.dp)
            ) {
                var checked by remember { mutableStateOf(false) }
                var checked2 by remember { mutableStateOf(false) }

                Text(
                    modifier = Modifier.padding(start = 4.dp),
                    text = "Extras *", style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,

                ) {

                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.primary,
                            uncheckedColor = ButtonPrimaryDisable,
                        ),



                    )
                    Text(
                        text = "Include Gift Wrap",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        modifier = Modifier.padding()
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,

                ) {

                    Checkbox(
                        checked = checked2,
                        onCheckedChange = { checked2 = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.primary,
                            uncheckedColor = ButtonPrimaryDisable,
                        ),
                        )
                    Text(
                        text = "Add Greeting Card",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        modifier = Modifier.padding()
                    )
                }


            }
            Spacer(modifier = Modifier.height(203.dp))
            Button(
                onClick = {
                   scope.launch {
                       snackbarHostState.showSnackbar(

                           message = "Your order has been placed!",
                           duration = SnackbarDuration.Short

                       )

                   }
                },
                modifier = Modifier.fillMaxWidth().height(44.dp),
                 enabled = enableButton1 && enableButton2,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    disabledContainerColor = ButtonPrimaryDisable,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContentColor = MaterialTheme.colorScheme.onPrimary


                )
            ){
                Icon(painter = painterResource(id = R.drawable.basket__shopping_cart), contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Place Order",
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

//@Preview
//@Composable
//private fun FestiveOrderFormPreview() {
//    WinterMagicSeriesTheme {
//        FestiveOrderForm()
//
//    }
//}