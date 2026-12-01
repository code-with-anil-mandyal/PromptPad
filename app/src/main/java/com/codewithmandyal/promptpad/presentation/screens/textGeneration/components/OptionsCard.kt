package com.codewithmandyal.promptpad.presentation.screens.textGeneration.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.ui.theme.Pink80


@Composable
fun OptionsCard(
    modifier: Modifier = Modifier,
    title: String,
    isSelected: Boolean = false,
    onSelect: (Boolean) -> Unit
) {
    Row(
        modifier = modifier
            .height(45.dp)
            .shadow(
                elevation = if (isSelected) 4.dp else 0.dp,
                shape = RoundedCornerShape(50.dp)
            )
            .background(
                color = if (isSelected) Color.White else Color(0xFFF5F5F5),
                shape = RoundedCornerShape(50.dp)
            )
            .clickable {
                onSelect(true)
            },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = if (isSelected) Pink80 else Color.Black,
            fontSize = if (isSelected) 14.sp else 12.sp,
            fontWeight =  if (isSelected) FontWeight.Medium else FontWeight.Medium
        )
    }
}
