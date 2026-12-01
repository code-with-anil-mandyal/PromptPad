package com.codewithmandyal.promptpad.domain.textgeneration

import com.codewithmandyal.promptpad.domain.textgeneration.model.TextGenerationRequest
import kotlinx.coroutines.flow.Flow

interface TextGenerationRepository {

    fun generateText(
        request: TextGenerationRequest
    ): Flow<String>

}