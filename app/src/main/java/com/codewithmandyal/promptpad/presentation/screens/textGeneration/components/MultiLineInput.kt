package com.codewithmandyal.promptpad.presentation.screens.textGeneration.components

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.ui.theme.Pink80
import com.codewithmandyal.promptpad.ui.theme.Purple80


@Composable
fun MultiLineInput(
    text: String,
    onValueChange: (String) -> Unit,
    onClear: () -> Unit
) {
    val maxCharacters = 4000

    val clipboardManager = LocalClipboardManager.current

    BasicTextField(
        value = text,
        onValueChange = { newValue ->
            if (newValue.length <= maxCharacters) {
                onValueChange(newValue)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .verticalScroll(rememberScrollState())
            .background(
                Color(0xFFF5F5F5),
                RoundedCornerShape(12.dp)
            )
            .padding(12.dp),
        textStyle = TextStyle(
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Start
        ),
        cursorBrush = SolidColor(Purple80),
        decorationBox = { innerTextField ->
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopStart
            ) {
                if (text.isEmpty()) {
                    Text(
                        text = "Paste or type your text here...",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                innerTextField()
            }
        }
    )

    Spacer(Modifier.height(10.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.clickable {
                    clipboardManager.getText()?.text?.let { pastedText ->
                        onValueChange(pastedText.take(4000))
                    }
                },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.ContentPaste,
                    contentDescription = "Paste",
                    tint = Color.Black,
                    modifier = Modifier.size(12.dp)
                )

                Spacer(Modifier.width(2.dp))

                Text(
                    text = "Paste",
                    style = TextStyle(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                        color = Color.Black
                    )
                )
            }

            Spacer(Modifier.width(5.dp))

            Row(
                modifier = Modifier.clickable { onClear() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.DeleteSweep,
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(12.dp)
                )

                Spacer(Modifier.width(2.dp))

                Text(
                    text = "Delete",
                    style = TextStyle(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                        color = Color.Black
                    )
                )
            }
        }

        Text(
            text = "${text.length}/$maxCharacters",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End,
            fontSize = 11.sp,
            color = Color.Gray
        )
    }
}
