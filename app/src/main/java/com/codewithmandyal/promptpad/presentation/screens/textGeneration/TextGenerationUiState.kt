package com.codewithmandyal.promptpad.presentation.screens.textGeneration

import com.codewithmandyal.promptpad.domain.textgeneration.model.GenerationTask
import com.codewithmandyal.promptpad.domain.textgeneration.model.OutputLength
import com.codewithmandyal.promptpad.domain.textgeneration.model.WritingTone

data class TextGenerationUiState(
    val input: String = "",
    val selectedTask: GenerationTask = GenerationTask.SUMMARIZE,
    val selectedTone: WritingTone = WritingTone.PROFESSIONAL,
    val selectedLength: OutputLength = OutputLength.MEDIUM,
    val generatedText: String = "",
    val isGenerating: Boolean = false,
    val error: String? = null,
    val generationTimeMs: Long? = null
) {
    val remainingCharacters: Int
        get() = 4000 - input.length

    val canGenerate: Boolean
        get() = input.isNotBlank() &&
                input.length <= 4000 &&
                !isGenerating
}