package com.codewithmandyal.promptpad.presentation.screens.textGeneration.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ResultField(
    result: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(
                Color(0xFFF5F5F5),
                RoundedCornerShape(12.dp)
            )
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
        contentAlignment = Alignment.TopStart
    ) {
        SelectionContainer {
            Text(
                text = result.ifEmpty { "Your result will appear here..." },
                fontSize = 14.sp,
                color = if (result.isEmpty()) Color.Gray else Color.Black,
                textAlign = TextAlign.Start,
                lineHeight = 21.sp
            )
        }
    }
}
