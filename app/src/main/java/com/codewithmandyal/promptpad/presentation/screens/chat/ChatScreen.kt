package com.codewithmandyal.promptpad.presentation.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.presentation.screens.chat.components.EmptyChatView
import com.codewithmandyal.promptpad.presentation.screens.components.Header
import com.codewithmandyal.promptpad.ui.theme.Background

@Composable
fun ChatScreen(
    onBackPress: () -> Unit
) {
    val state = 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        // Fixed header
        Header(
            "Chat",
            "Streaming conversation",
            R.drawable.ic_back_arrow_new,
            onLeftClick = onBackPress,
            isChat = true
        )

        // Scrollable chat content
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (state) {
                0 -> {
                    EmptyChatView()
                }

                else -> {
                    // Chat messages will go here
                }
            }
        }

        // Fixed footer
        //ChatInputField()
    }
}




