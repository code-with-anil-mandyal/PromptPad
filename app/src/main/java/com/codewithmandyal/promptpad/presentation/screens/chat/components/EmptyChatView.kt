package com.codewithmandyal.promptpad.presentation.screens.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.ui.theme.Purple80


@Composable
fun EmptyChatView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Icon container
        Box(
            modifier = Modifier
                .size(100.dp)
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 50.dp,
                        color = Color.Black.copy(alpha = 0.2f),
                        offset = DpOffset(x = 0.dp, y = 4.dp)
                    )
                )
                .background(
                    color = Color.White,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = Purple80,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Title
        Text(
            text = "Start a Conversation",
            style = TextStyle(
                color = Color.Black,
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

        )

        Spacer(modifier = Modifier.height(5.dp))

        // Description
        Text(
            text = "Ask questions, craft fresh copy, or dive into technical concepts.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.LightGray,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(15.dp))

        SuggestedMessage(
            "Explain Kotlin coroutines simply",
            R.drawable.ic_code_message
        )

        Spacer(modifier = Modifier.height(5.dp))

        SuggestedMessage(
            "Write a short product description",
            R.drawable.ic_write_purple
        )

        Spacer(modifier = Modifier.height(5.dp))

        SuggestedMessage(
            "Give me 5 interview questions on Android",
            R.drawable.ic_asked_question
        )
    }
}
