package com.codewithmandyal.promptpad.presentation.screens.textGeneration

import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Recycling
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.codewithmandyal.promptpad.R
import com.codewithmandyal.promptpad.domain.textgeneration.model.GenerationTask
import com.codewithmandyal.promptpad.domain.textgeneration.model.OutputLength
import com.codewithmandyal.promptpad.domain.textgeneration.model.WritingTone
import com.codewithmandyal.promptpad.presentation.screens.components.Header
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.ErrorCard
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.InputCard
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.OptionsCard
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.ResultField
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.ShimmerLine
import com.codewithmandyal.promptpad.presentation.screens.textGeneration.components.TemplateChip
import com.codewithmandyal.promptpad.ui.theme.Background
import com.codewithmandyal.promptpad.ui.theme.Pink80

@Preview
@Composable
fun TextGenerationScreen(
    onBackPress: () -> Unit,
    viewModel: TextGenerationViewModel = hiltViewModel()
) {

    val clipboardManager = LocalClipboardManager.current

    val context = LocalContext.current

    val uiState by viewModel.uiState.collectAsState()

    val state = when {
        uiState.error != null -> 3
        uiState.isGenerating -> 1
        uiState.generatedText.isNotEmpty() -> 2
        else -> 0
    }

    val selectedTemplate = when (uiState.selectedTask) {
        GenerationTask.SUMMARIZE -> "Summarize"
        GenerationTask.REWRITE -> "Rewrite"
        GenerationTask.DRAFT_EMAIL -> "Draft Email"
    }

    val selectedOption = if (selectedTemplate == "Summarize") {
        "Summarize Length"
    } else {
        "Tone"
    }

    val selectedLength = if (selectedTemplate == "Summarize") {
        uiState.selectedLength.label
    } else {
        uiState.selectedTone.label
    }



    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        stickyHeader {
            Header(
                "Text Generation",
                "One-shot prompts",
                R.drawable.ic_back_arrow_new,
                onLeftClick = {
                    onBackPress()
                }
            )
        }

        item {
            Spacer(Modifier.height(15.dp))
        }

        item {

            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly) {

                TemplateChip(
                    icon = R.drawable.ic_summarize_white,
                    title = "Summarize",
                    isSelected = selectedTemplate == "Summarize",
                    onSelect = {
                        viewModel.selectTask(GenerationTask.SUMMARIZE)

                    }
                )



                TemplateChip(
                    icon = R.drawable.ic_rewrite_white,
                    title = "Rewrite",
                    isSelected = selectedTemplate == "Rewrite",
                    onSelect = {
                        viewModel.selectTask(GenerationTask.REWRITE)
                    }
                )



                TemplateChip(
                    icon = R.drawable.ic_email_draft_white,
                    title = "Draft Email",
                    isSelected = selectedTemplate == "Draft Email",
                    onSelect = {
                        viewModel.selectTask(GenerationTask.DRAFT_EMAIL)
                    }
                )

            }

        }

        item {
            Spacer(Modifier.height(15.dp))
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 2.dp,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 10.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {


                    Icon(
                        painter = painterResource(R.drawable.ic_rewrite_white),
                        contentDescription = "",
                        tint = Pink80,
                        modifier = Modifier.size(30.dp)
                    )



                    Text(
                        text = selectedOption,
                        style = TextStyle(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = Pink80
                        )
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(
                            Color(0xFFF5F5F5),
                            RoundedCornerShape(25.dp)
                        )
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    if(selectedOption == "Tone"){

                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Professional",
                            isSelected = selectedLength == "Professional",
                            onSelect = { viewModel.selectTone(WritingTone.PROFESSIONAL) }
                        )

                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Friendly",
                            isSelected = selectedLength == "Friendly",
                            onSelect = {viewModel.selectTone(WritingTone.FRIENDLY) }
                        )


                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Formal",
                            isSelected = selectedLength == "Formal",
                            onSelect = { viewModel.selectTone(WritingTone.FORMAL) }
                        )


                    }else{

                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Short",
                            isSelected = selectedLength == "Short",
                            onSelect = { viewModel.selectLength(OutputLength.SHORT) }
                        )

                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Medium",
                            isSelected = selectedLength == "Medium",
                            onSelect = { viewModel.selectLength(OutputLength.MEDIUM) }
                        )

                        OptionsCard(
                            modifier = Modifier.weight(1f),
                            title = "Detailed",
                            isSelected = selectedLength == "Detailed",
                            onSelect = { viewModel.selectLength(OutputLength.DETAILED) }
                        )

                    }


                }

            }
        }

        item {
            Spacer(Modifier.height(15.dp))
        }

        item {

            InputCard(
                value = uiState.input,
                onValueChange = viewModel::updateInput,
                onClear = { viewModel.updateInput("") }
            )

        }

        item {
            Spacer(Modifier.height(15.dp))
        }

        item {



            //val gradientColors = listOf(Color(0xFF7C3AED), Color(0xFF1A73E8))
            //val gradientColorsDisabled = listOf(Color.LightGray, Color.LightGray)

            val gradientColors = if (uiState.canGenerate) {

                listOf(Color(0xFF7C3AED), Color(0xFF1A73E8))

            } else {
                listOf(Color.LightGray, Color.LightGray)
            }

            Column(
                modifier = Modifier
                    .height(46.dp)
                    .padding(horizontal = 16.dp)
                    .background(
                        brush = Brush.horizontalGradient(colors = gradientColors),
                        shape = RoundedCornerShape(25.dp)
                    )
                    .fillMaxWidth()
                    .clickable(
                        enabled = uiState.canGenerate
                    ){
                        viewModel.generateText()
                    }
                ,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxHeight(),
                    verticalAlignment = Alignment.CenterVertically
                ) {


                    if (uiState.isGenerating){
                        CircularProgressIndicator(
                            modifier = Modifier.size(25.dp),
                            color = Color.White
                        )
                    }else{
                        Icon(
                            painter = painterResource(R.drawable.ic_summarize_white),
                            contentDescription = "Arrow",
                            tint = Color.White,
                            modifier = Modifier.size(25.dp)
                        )
                    }


                    Spacer(Modifier.width(5.dp))


                    Text(
                        text = if (uiState.isGenerating) "Generating..." else "Generate",
                        style = TextStyle(
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    )

                }

            }
        }

        item {
            Spacer(Modifier.height(15.dp))
        }

        item {

            when(state){
                0 -> {
                    // Empty state
                }

                1, 2 -> {
                    // Loading state // Success state

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .shadow(
                                elevation = 2.dp,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 10.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                painter = painterResource(R.drawable.ic_ai_result),
                                contentDescription = "",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(30.dp)
                            )

                            Spacer(Modifier.width(5.dp))

                            Column() {

                                Text(
                                    text = "Result",
                                    style = TextStyle(
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 18.sp,
                                        color = Color.Black
                                    )
                                )

                                uiState.generationTimeMs?.let { time ->
                                    Text(
                                        text = "Generated in ${time}ms",
                                        style = TextStyle(
                                            fontWeight = FontWeight.Normal,
                                            fontSize = 10.sp,
                                            color = Color.Gray
                                        )
                                    )
                                }
                            }

                        }

                        Spacer(Modifier.height(5.dp))

                        if (uiState.generatedText.isNotEmpty()) {
                            Log.e("check_generation", "generatedText: ${uiState.generatedText}")
                            ResultField(uiState.generatedText)

                        }else if(uiState.isGenerating){
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                ShimmerLine(widthFraction = 1f)
                                ShimmerLine(widthFraction = 0.9f)
                                ShimmerLine(widthFraction = 0.7f)
                            }
                        }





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
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .alpha(
                                            if (uiState.isGenerating) 0.4f else 1f
                                        )
                                        .clickable(
                                            enabled = !uiState.isGenerating &&
                                                    uiState.generatedText.isNotBlank()
                                        ) {
                                            clipboardManager.setText(
                                                AnnotatedString(uiState.generatedText)
                                            )

                                            Toast.makeText(
                                                context,
                                                "Copied to clipboard",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                ) {

                                    Icon(
                                        imageVector = Icons.Outlined.ContentCopy,
                                        contentDescription = "",
                                        tint = Color.Black,
                                        modifier = Modifier.size(12.dp)
                                    )


                                    Spacer(Modifier.width(2.dp))

                                    Text(
                                        text = "Copy",
                                        style = TextStyle(
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 10.sp,
                                            color = Color.Black
                                        )
                                    )
                                }

                                Spacer(Modifier.width(5.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .alpha(
                                            if (uiState.isGenerating) 0.4f else 1f
                                        )
                                        .clickable(
                                            enabled = !uiState.isGenerating &&
                                                    uiState.generatedText.isNotBlank()
                                        ) {
                                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(Intent.EXTRA_TEXT, uiState.generatedText)
                                            }

                                            context.startActivity(
                                                Intent.createChooser(shareIntent, "Share result")
                                            )
                                        }
                                ) {

                                    Icon(
                                        imageVector = Icons.Outlined.Share,
                                        contentDescription = "",
                                        tint = Color.Black,
                                        modifier = Modifier.size(12.dp)
                                    )

                                    Spacer(Modifier.width(2.dp))

                                    Text(
                                        text = "Share",
                                        style = TextStyle(
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 10.sp,
                                            color = Color.Black
                                        )
                                    )
                                }
                            }


                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .alpha(
                                        if (uiState.isGenerating) 0.4f else 1f
                                    )
                                    .clickable(
                                        enabled = !uiState.isGenerating &&
                                                uiState.input.isNotBlank()
                                    ) {
                                        viewModel.generateText()
                                    }
                            ) {

                                Icon(
                                    imageVector = Icons.Outlined.Recycling,
                                    contentDescription = "",
                                    tint = Pink80,
                                    modifier = Modifier.size(12.dp)
                                )

                                Spacer(Modifier.width(2.dp))

                                Text(
                                    text = "Regenerate",
                                    style = TextStyle(
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 10.sp,
                                        color = Pink80
                                    )
                                )
                            }


                        }

                    }
                }

                3 -> {
                    // Error state

                    ErrorCard(
                        message = uiState.error?:"Something went wrong. Check your connection and try again.",
                        onRetry = {
                            viewModel.generateText()
                        }
                    )
                }
            }


        }

        item {
            Spacer(Modifier.height(20.dp))
        }

    }
}