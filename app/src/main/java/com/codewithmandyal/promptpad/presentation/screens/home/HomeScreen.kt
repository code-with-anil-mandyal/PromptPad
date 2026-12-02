package com.codewithmandyal.promptpad.presentation.screens.home

import android.util.Log
import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.data.getHomeFeatures
import com.codewithmandyal.promptpad.presentation.screens.components.Header
import com.codewithmandyal.promptpad.ui.theme.Background

@Preview
@Composable
fun HomeScreen(
    openTextGeneration: () -> Unit,
    openChat: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        Header(
            "PromptPad",
            "Gemini on Android",
            R.drawable.gemini_ai,
            onLeftClick = {}
        )

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .padding(bottom = 10.dp)
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {

            Text(
                text = "What would you like to do today?",
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 25.sp,
                    color = Color.Black
                )
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Choose an AI capability or resume your last session.",
                style = TextStyle(
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    color = Color.Black
                )
            )

            Spacer(Modifier.height(20.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(vertical = 10.dp, horizontal = 0.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(getHomeFeatures()){
                    Box(
                        modifier = Modifier
                            .height(150.dp)
                            .fillMaxWidth()
                            .shadow(
                                elevation = 6.dp,
                                shape = RoundedCornerShape(15.dp),
                                        ambientColor = Color(0x1A1A73E8),
                                        spotColor = Color(0x331A73E8)
                            )
                            .background(
                                Color.White,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .padding(10.dp)
                            .clickable(onClick = {
                                when(it.id){
                                    1 ->{

                                        openChat()
                                    }
                                    2 ->{
                                        openTextGeneration()
                                    }

                                    3->{

                                    }
                                    else ->{

                                    }
                                }
                            })
                    ) {

                        Column(
                            modifier = Modifier
                                .size(30.dp)
                                .background(
                                    color = Color(0xFFF5F5F5),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .align(Alignment.TopEnd),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Icon(
                                painter = painterResource(R.drawable.ic_top_right),
                                contentDescription = "Arrow",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(10.dp)
                            )

                        }




                            Icon(
                                painter = if(it.id == 1)
                                    painterResource(R.drawable.ic_chat_new)
                                else if(it.id == 2)
                                    painterResource(R.drawable.ic_text_generation)
                                else if(it.id == 3)
                                    painterResource(R.drawable.ic_image_vision)
                                else
                                 painterResource(R.drawable.ic_code),
                                contentDescription = "Arrow",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(50.dp)
                            )



                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.Start
                        ) {


                            Text(
                                text = it.title,
                                style = TextStyle(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            )

                            Spacer(Modifier.height(5.dp))

                            Text(
                                text = it.subTitle,
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = Color.Black
                                )
                            )


                        }

                    }
                }
            }


//            Spacer(Modifier.height(20.dp))
//
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 10.dp)
//            ) {
//
//                Icon(
//                    imageVector = Icons.Outlined.Timer,
//                    contentDescription = "Timer",
//                    tint = Color(0xFF1A73E8),
//                    modifier = Modifier.size(15.dp)
//                )
//
//                Spacer(Modifier.width(10.dp))
//
//                Text(
//                    text = "Recent activity",
//                    style = TextStyle(
//                        fontWeight = FontWeight.SemiBold,
//                        fontSize = 15.sp,
//                        color = Color.Black
//                    )
//                )
//            }
//
//            Spacer(Modifier.height(10.dp))
//
//
//            Row(
//                modifier = Modifier
//                    .padding(horizontal = 10.dp)
//                    .height(56.dp)
//                    .fillMaxWidth()
//                    .shadow(
//                        elevation = 6.dp,
//                        shape = RoundedCornerShape(10.dp),
//                        ambientColor = Color(0x1A1A73E8),
//                        spotColor = Color(0x331A73E8)
//                    )
//                    .background(
//                        color = Color.White,
//                        shape = RoundedCornerShape(10.dp)
//                    )
//                    .padding(horizontal = 10.dp),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement =  Arrangement.SpaceBetween
//            ) {
//
//                Row(
//                    modifier = Modifier
//                        .fillMaxHeight(),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        painter = painterResource(R.drawable.ic_recent),
//                        contentDescription = "Recent",
//                        tint = Color.Unspecified,
//                        modifier = Modifier.size(35.dp)
//                    )
//
//                    Spacer(Modifier.width(5.dp))
//
//                    Text(
//                        text = "Financial Receipt Analysis",
//                        style = TextStyle(
//                            fontWeight = FontWeight.SemiBold,
//                            fontSize = 15.sp,
//                            color = Color.Black
//                        )
//                    )
//                }
//
//                Text(
//                    text = "12m ago",
//                    style = TextStyle(
//                        fontSize = 10.sp,
//                        fontWeight = FontWeight.Light,
//                        color = Color.Gray
//                    )
//                )
//
//            }


            //Button

//            Spacer(Modifier.height(15.dp))
//
//            val gradientColors = listOf(Color(0xFF7C3AED), Color(0xFF1A73E8))
//
//
//            Column(
//                modifier = Modifier
//                    .height(46.dp)
//                    .padding(horizontal = 10.dp)
//                    .background(
//                        brush = Brush.horizontalGradient(colors = gradientColors),
//                        shape = RoundedCornerShape(25.dp)
//                    )
//                    .fillMaxWidth(),
//                verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//
//                Row(
//                    modifier = Modifier
//                        .fillMaxHeight(),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Text(
//                        text = "Continue session",
//                        style = TextStyle(
//                            fontWeight = FontWeight.SemiBold,
//                            color = Color.White,
//                            fontSize = 15.sp
//                        )
//                    )
//
//                    Spacer(Modifier.width(10.dp))
//
//                    Icon(
//                        imageVector = Icons.Outlined.ArrowForward,
//                        contentDescription = "Arrow",
//                        tint = Color.White,
//                        modifier = Modifier.size(15.dp)
//                    )
//                }
//
//            }


        }



    }



}