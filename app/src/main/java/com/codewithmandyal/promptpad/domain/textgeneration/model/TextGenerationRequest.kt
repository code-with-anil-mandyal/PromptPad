package com.codewithmandyal.promptpad.domain.textgeneration.model

data class TextGenerationRequest(
    val task: GenerationTask,
    val input: String,
    val tone: WritingTone = WritingTone.PROFESSIONAL,
    val length: OutputLength = OutputLength.MEDIUM
)