package com.codewithmandyal.promptpad.presentation.screens.textGeneration

import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithmandyal.promptpad.domain.textgeneration.TextGenerationRepository
import com.codewithmandyal.promptpad.domain.textgeneration.model.GenerationTask
import com.codewithmandyal.promptpad.domain.textgeneration.model.OutputLength
import com.codewithmandyal.promptpad.domain.textgeneration.model.TextGenerationRequest
import com.codewithmandyal.promptpad.domain.textgeneration.model.WritingTone
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class TextGenerationViewModel @Inject constructor(
    private val repository: TextGenerationRepository
): ViewModel(){

    private val _uiState = MutableStateFlow(TextGenerationUiState())
    val uiState : StateFlow<TextGenerationUiState> = _uiState.asStateFlow()

    private var generationJob : Job? = null

    fun updateInput(value : String){
        _uiState.update {
            it.copy(
                input = value.take(4000),
                error = null
            )
        }
    }

    fun selectTask(task: GenerationTask){
        _uiState.update {
            it.copy(
                selectedTask = task, error = null
            )
        }
    }

    fun selectTone(tone: WritingTone){
        _uiState.update {
            it.copy(
                selectedTone = tone,
                error = null
            )
        }
    }

    fun selectLength(length: OutputLength){
        _uiState.update {
            it.copy(
                selectedLength = length,
                error = null
            )
        }
    }


    fun generateText() {

       // generateTextTest()
        //generateTextErrorTest()

        val currentState = _uiState.value

        if (!currentState.canGenerate) return

        generationJob?.cancel()

        generationJob = viewModelScope.launch {

            val startTime = SystemClock.elapsedRealtime()

            _uiState.update {
                it.copy(
                    generatedText = "",
                    isGenerating = true,
                    error = null,
                    generationTimeMs = null
                )
            }

            try {
                val request = TextGenerationRequest(
                    task = currentState.selectedTask,
                    input = currentState.input,
                    tone = currentState.selectedTone,
                    length = currentState.selectedLength
                )

                Log.e("check_generation", "request ${request}")

                repository.generateText(request)
                    .collect { chunk ->
                        _uiState.update {
                            it.copy(
                                generatedText = it.generatedText + chunk
                            )
                        }
                    }

                val generationTime =
                    SystemClock.elapsedRealtime() - startTime

                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        generationTimeMs = generationTime
                    )
                }

            } catch (exception: CancellationException) {
                throw exception

            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        error = exception.message
                            ?: "Something went wrong. Please try again.",
                        generationTimeMs = null
                    )
                }

                Log.e("check_generation", "exception ${exception.message}")
            }
        }
    }



    fun generateTextTest() {

        val currentState = _uiState.value
        if (!currentState.canGenerate) return

        generationJob?.cancel()

        generationJob = viewModelScope.launch {

            val startTime = SystemClock.elapsedRealtime()

            _uiState.update {
                it.copy(
                    generatedText = "",
                    isGenerating = true,
                    error = null,
                    generationTimeMs = null
                )
            }

            try {
                delay(5_000)

                val dummyText = """
                Lorem ipsum dolor sit amet, consectetur adipiscing elit.
                Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.

                Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris
                nisi ut aliquip ex ea commodo consequat.

                Duis aute irure dolor in reprehenderit in voluptate velit esse
                cillum dolore eu fugiat nulla pariatur.

                Excepteur sint occaecat cupidatat non proident, sunt in culpa
                qui officia deserunt mollit anim id est laborum.
            """.trimIndent()

                val generationTime = SystemClock.elapsedRealtime() - startTime

                _uiState.update {
                    it.copy(
                        generatedText = dummyText,
                        isGenerating = false,
                        error = null,
                        generationTimeMs = generationTime
                    )
                }

            } catch (exception: CancellationException) {

                throw exception

            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        error = exception.message
                            ?: "Something went wrong. Please try again.",
                        generationTimeMs = null
                    )
                }
            }
        }
    }


    fun generateTextErrorTest() {
        val currentState = _uiState.value

        if (!currentState.canGenerate) return

        generationJob?.cancel()

        generationJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    generatedText = "",
                    isGenerating = true,
                    error = null
                )
            }

            delay(2000)

            _uiState.update {
                it.copy(
                    isGenerating = false,
                    generatedText = "",
                    error = "Something went wrong. Check your connection and try again."
                )
            }
        }
    }

    fun clearResult(){

        generationJob?.cancel()
        generationJob = null

        _uiState.update {
            it.copy(
                generatedText = "",
                isGenerating = false,
                error = null
            )
        }
    }

    fun cancelGeneration(){

        generationJob?.cancel()
        generationJob = null

        _uiState.update {
            it.copy(
                isGenerating = false
            )
        }
    }

}