package com.codewithmandyal.promptpad.presentation.screens.textGeneration.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.ui.theme.Purple80

@Composable
fun TemplateChip(
    icon: Int,
    title: String,
    isSelected : Boolean = false,
    onSelect: (Boolean) -> Unit
) {



    Row (
        modifier = Modifier.wrapContentWidth(
            align = Alignment.CenterHorizontally
        ).background(
                if (isSelected) Purple80 else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(50)
            ).clickable{
            onSelect(true)
        }
            .padding(
                horizontal = 10.dp,
                vertical = 5.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {


        Icon(
            painter = painterResource(icon),
            contentDescription = "",
            tint = if (isSelected) Color(0xFFFFFFFF) else Color(0xFF000000),
            modifier = Modifier.size(25.dp)
        )

        Spacer(Modifier.width(2.dp))

        Text(
            text = title,
            style = TextStyle(
                color = if (isSelected) Color(0xFFFFFFFF) else Color(0xFF000000),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        )

    }


}