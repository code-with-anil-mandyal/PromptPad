package com.codewithmandyal.promptpad.data.textgeneration

import com.codewithmandyal.promptpad.domain.textgeneration.PromptBuilder
import com.codewithmandyal.promptpad.domain.textgeneration.TextGenerationRepository
import com.codewithmandyal.promptpad.domain.textgeneration.model.TextGenerationRequest
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.FirebaseAI
import com.google.firebase.ai.type.GenerativeBackend
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject


class GeminiTextGenerationRepository @Inject constructor() : TextGenerationRepository {

    private val model by lazy {
        FirebaseAI
            .getInstance(FirebaseApp.getInstance(), GenerativeBackend.googleAI())
            .generativeModel("gemini-3.5-flash-lite")
    }

    override fun generateText(request: TextGenerationRequest): Flow<String> = flow {

        val prompt = PromptBuilder.build(request)

        model.generateContentStream(prompt).collect { response ->

            val chunk = response.text

            if(!chunk.isNullOrEmpty()){

                emit(chunk)

            }

        }
    }
}