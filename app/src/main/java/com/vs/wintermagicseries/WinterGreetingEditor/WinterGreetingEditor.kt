package com.vs.wintermagicseries.WinterGreetingEditor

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vs.wintermagicseries.R
import com.vs.wintermagicseries.WinterGreetingEditor.components.ColorSelect
import com.vs.wintermagicseries.WinterGreetingEditor.components.FontFamilySelect
import com.vs.wintermagicseries.WinterGreetingEditor.components.FontSizeSelect
import com.vs.wintermagicseries.WinterGreetingEditor.util.annotatedStringTransformation
import com.vs.wintermagicseries.WinterGreetingEditor.util.giveBackground
import com.vs.wintermagicseries.WinterGreetingEditor.util.giveBorder
import com.vs.wintermagicseries.ui.theme.Montserrat
import com.vs.wintermagicseries.ui.theme.WinterColors
import com.vs.wintermagicseries.ui.theme.bodyMediumForEditor
import com.vs.wintermagicseries.ui.theme.titleForEditor
import com.vs.wintermagicseries.ui.theme.titleLargeForEditor

@Composable
fun WinterRoot (viewModel: WinterGreetingViewModel =viewModel()) {
    val state by  viewModel.state.collectAsStateWithLifecycle()
    WinterEditor(
        state = state,
        onAction = viewModel :: onAction
    )
}
@Composable
fun WinterEditor(modifier: Modifier = Modifier,
                 state: WinterGreetingState ,
                 onAction: (WinterGreetingAction) -> Unit ) {

    val context = LocalContext.current
    val themes = listOf("Golden Eve", "Snowy Night", "Evergreen Wish" , "Frosty Light")
    val colorList = listOf(Color(0xffFFFFFF) ,Color(0xffFFF2E9),
        Color(0xffF7E6C7),Color(0xff943112),Color(0xff0D1040))
    var selectedTheme by remember { mutableStateOf(themes[0]) }
    var selectedcolor by  remember { mutableStateOf(colorList[0]) }
    var expanded by remember { mutableStateOf(false) }
    var colorExpanded by remember { mutableStateOf(false) }
    val goldeneveBg = context.getDrawable(R.drawable.golden_eve_decor)?.toBitmap()?.asImageBitmap()
    val snowy_night_bottom = context.getDrawable(R.drawable.snowy_night_decor_bottom)?.toBitmap()?.asImageBitmap()
    val snowy_night_top = context.getDrawable(R.drawable.snowy_night_decor_top)?.toBitmap()?.asImageBitmap()
    val frosty_light_bottom = context.getDrawable(R.drawable.frosty_light_bottom)?.toBitmap()?.asImageBitmap()
    val frosty_light_top = context.getDrawable(R.drawable.frosty_light_top)?.toBitmap()?.asImageBitmap()
    val evergreen_wish_bottom = context.getDrawable(R.drawable.evergreen_wish_bottom)?.toBitmap()?.asImageBitmap()
    val  evergreen_wish_top_left= context.getDrawable(R.drawable.evergreen_wish_top_left)?.toBitmap()?.asImageBitmap()
    val  evergreen_wish_top_right = context.getDrawable(R.drawable.evergreen_wish_top_right)?.toBitmap()?.asImageBitmap()
    val  frosty_night_sparkle = context.getDrawable(R.drawable.frosty)?.toBitmap()?.asImageBitmap()


    Scaffold(modifier= modifier
        .fillMaxSize()
        .background(
            color = Color.White
        )
        .padding(top = 40.dp),
        floatingActionButtonPosition = FabPosition.Start,
        floatingActionButton = {

        },


        ) { paddingValues ->
        Column(modifier = Modifier
            .background(Color.White)
            .padding(paddingValues)
            .fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Winter Greeting Editor",
                style = MaterialTheme.typography.titleForEditor,
                color = WinterColors.Text)
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 26.dp),
                verticalAlignment = Alignment.CenterVertically ,

            ) {

                Column(modifier = Modifier.weight(1f)) {

                    Row(
                        modifier = Modifier
                            .width(332.dp)
                            .height(40.dp)
                            .border(
                                width = 1.dp,
                                color = Color(0xffBFC1E2),
                                shape = RoundedCornerShape(10.dp)
                            ),

                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        Text(
                            modifier = Modifier.padding(horizontal = 12.dp,),
                            text = selectedTheme,
                            style = MaterialTheme.typography.bodyMediumForEditor,
                            color = WinterColors.Text
                        )

                        Icon(
                            painter = painterResource(
                                id = if (expanded) {
                                    R.drawable.arrow_up
                                } else {
                                    R.drawable.arrow_down
                                }
                            ),
                            tint = WinterColors.Text,
                            contentDescription = null,
                            modifier = Modifier.clickable {
                                expanded = !expanded
                            }
                        )


                    }

                    BoxWithConstraints {
                        maxWidth
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier
                                .width(332.dp)
                                .background(
                                    color = Color.White,
                                ),
                            offset = DpOffset(y = 2.dp, x = 0.dp),
                            border = BorderStroke(
                                width = 1.dp,
                                color = Color(0xffBFC1E2)
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            themes.forEach { item ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = item,
                                            style = MaterialTheme.typography.bodyMediumForEditor,
                                            color = WinterColors.Text
                                        )
                                    },
                                    onClick = {
                                        selectedTheme = item
                                        expanded = false


                                    },

                                    )
                            }

                        }

                    }
                }
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(40.dp)
                        .border(
                            width = 1.dp,
                            color = Color(0xffBFC1E2),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clip(
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.share),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )

                }


            }
            Spacer(modifier = Modifier.height(16.dp))
            Column(modifier = Modifier
                .fillMaxSize()
                .giveBackground(
                    selected = selectedTheme
                )
                .drawBehind {
                    val height = size.height
                    val width = size.width
                    when (selectedTheme) {

                        "Golden Eve" -> drawImage(
                            image = goldeneveBg!!,
                            dstOffset = IntOffset(
                                (width * 0.05f).toInt(),
                                (height * 0.05f).toInt()
                            )
                        )

                        "Snowy Night" -> {

                            drawImage(
                                image = snowy_night_top!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height * 0.0f).toInt()
                                )
                            )
                            drawImage(
                                image = snowy_night_bottom!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height - snowy_night_bottom.height).toInt()
                                )
                            )

                        }

                        "Evergreen Wish" -> {
                            drawImage(
                                image = evergreen_wish_top_left!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height * 0.0f).toInt()
                                )
                            )
                            drawImage(
                                image = evergreen_wish_top_right!!, dstOffset = IntOffset(
                                    (width - evergreen_wish_top_right.width).toInt(),
                                    (height * 0.0f).toInt()
                                )
                            )
                            drawImage(
                                image = evergreen_wish_bottom!!, dstOffset = IntOffset(
                                    0,
                                    (height - evergreen_wish_bottom.height).toInt()
                                )
                            )
                        }

                        "Frosty Light" -> {
                            drawImage(
                                image = frosty_light_top!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height * 0.0f).toInt()
                                )
                            )
                            drawImage(
                                image = frosty_night_sparkle!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height - (frosty_night_sparkle.height + frosty_light_bottom!!.height)).toInt()
                                )
                            )
                            drawImage(
                                image = frosty_light_bottom!!, dstOffset = IntOffset(
                                    (width * 0.0f).toInt(),
                                    (height - frosty_light_bottom.height).toInt()
                                )
                            )


                        }

                    }

                }, horizontalAlignment = Alignment.CenterHorizontally,
                ) {

                Spacer(modifier = Modifier.height(200.dp))


                SelectionContainer {
                   state.textFieldValue.text
                }

                Box(
                    modifier = Modifier
                        .width(380.dp)
                        .height(261.dp)
                        .giveBorder(selected = selectedTheme)
                        .padding(16.dp), // Add padding inside the border
                    contentAlignment = Alignment.Center // Center the content
                ) {
                    BasicTextField(
                        value = state.textFieldValue,

                        onValueChange = {
                            onAction(WinterGreetingAction.onValueChange(it))

                        },
                        visualTransformation = annotatedStringTransformation(state.textFieldValue.annotatedString)
                        ,

                        modifier = Modifier
                            .width(380.dp)
                            .height(261.dp),
                        textStyle = TextStyle(
                            color = if (selectedTheme == "Frosty Light") Color(0xff0D1040) else Color.White,
                            fontWeight = FontWeight.Normal,
                            fontSize = 18.sp,
                            fontFamily = Montserrat,
                            lineHeight = MaterialTheme.typography.bodyMediumForEditor.lineHeight,
                            textAlign = TextAlign.Center

                        ),

                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center

                            ) {
                                if (state.textFieldValue.text.isEmpty()) {
                                    Text(
                                        "Type your\ngreeting here...",

                                        style = MaterialTheme.typography.titleLargeForEditor,
                                        color = when (selectedTheme) {
                                            "Snowy Night" -> Color.White
                                            "Frosty Light" -> Color.Black

                                            else -> {
                                                Color(0xffF7E6C7)
                                            }
                                        },

                                        modifier = Modifier.padding(),
                                        textAlign = TextAlign.Center,
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic
                                    )
                                }
                                innerTextField()
                            }

                        }


                    )


                }
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .height(
                        250.dp
                    ) ,
                     verticalArrangement = Arrangement.Bottom ,
                     horizontalAlignment = Alignment.CenterHorizontally) {


                if (colorExpanded) {
                   Row(
                        modifier = Modifier
                            .height(40.dp)
                            .width(200.dp)
                            .clip(
                                shape = RoundedCornerShape(8.dp)
                            )
                            .background(
                                color = Color.White
                            ),
                        horizontalArrangement = Arrangement.SpaceEvenly ,
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        colorList.forEach { color ->
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xffBFC1E2)
                                    )
                                    .background(color = color)
                                    .clickable {
                                        selectedcolor = color
                                        colorExpanded = false

                                    })
                        }
                    }
                }
                    Spacer( modifier = Modifier.height(2.dp))
                Row(
                    modifier = Modifier
                        .width(342.dp)
                        .height(50.dp)
                        .clip(
                            shape = RoundedCornerShape(16.dp)
                        )
                        .background(
                            color = Color.White
                        ),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    IconButton(
                        onClick = {onAction(WinterGreetingAction.toggleBold) },
                        modifier = Modifier.size(34.dp).background(
                            color = if(state.isBold) Color.LightGray.copy(alpha = 0.9f) else Color.White
                        )
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.bold),
                            contentDescription = null
                        )
                    }
                    IconButton(
                        onClick = { /*TODO*/ },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ittalic),
                            contentDescription = null
                        )
                    }
                    IconButton(
                        onClick = { /*TODO*/ },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.underline),
                            contentDescription = null
                        )
                    }

                    ColorSelect(
                        onArrowClick = { colorExpanded = !colorExpanded },
                        expanded = colorExpanded,
                        selectedcolor = selectedcolor
                    )
                    FontFamilySelect()
                    FontSizeSelect()

                    IconButton(
                        onClick = { onAction(WinterGreetingAction.onReset) },
                        modifier = Modifier.size(34.dp)

                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.reset),
                            contentDescription = null
                        )
                    }

                }

            }

            }
        }

    }
}

@Preview
@Composable
private fun WinterEditorPreview() {
   WinterRoot()
}