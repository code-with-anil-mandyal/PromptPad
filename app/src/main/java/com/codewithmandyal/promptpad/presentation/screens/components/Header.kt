package com.codewithmandyal.promptpad.presentation.screens.components

import android.graphics.drawable.Drawable
import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.ui.theme.Background

@Composable
fun Header(
    title : String,
    subTitle : String,
    leftIcon : Int,
    onLeftClick: () -> Unit,
    isChat: Boolean = false
) {

    Row(
        modifier = Modifier.fillMaxWidth()
            .height(56.dp)
            .dropShadow(
                shape = RectangleShape,
                shadow = Shadow(
                    radius = 6.dp,
                    color = Color.Black.copy(alpha = 0.2f),
                    offset = DpOffset(x = 0.dp, y = 4.dp)
                )
            )
            .background(Background)
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(
            modifier = Modifier
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                painter = painterResource(leftIcon),
                contentDescription = "",
                modifier = Modifier.size(24.dp)
                    .clickable(onClick = onLeftClick),
                tint = Color.Unspecified
            )

            Spacer(Modifier.width(5.dp))

            Column(
                modifier = Modifier
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = title,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )



                Text(
                    text = subTitle,
                    style = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )
                )
            }
        }


        if(!isChat){

            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = "Settings",
                modifier = Modifier.size(24.dp),
                tint = Color.Unspecified
            )

        }

        if(isChat){


            Row(
                modifier = Modifier
                    .fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Outlined.History,
                    contentDescription = "History",
                    modifier = Modifier.size(22.dp),
                    tint = Color.Black
                )

                Spacer(Modifier.width(10.dp))

                Icon(
                    painter = painterResource(R.drawable.ic_new_chat),
                    contentDescription = "New Chat",
                    modifier = Modifier.size(30.dp),
                    tint = Color.Unspecified
                )

                Spacer(Modifier.width(10.dp))
            }


        }




    }

}