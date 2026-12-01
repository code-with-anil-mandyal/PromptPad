package com.codewithmandyal.promptpad.di

import com.codewithmandyal.promptpad.data.textgeneration.GeminiTextGenerationRepository
import com.codewithmandyal.promptpad.domain.textgeneration.TextGenerationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TextGenerationModule{

    @Binds
    @Singleton
    abstract fun bindTextGenerationRepository(
        repository: GeminiTextGenerationRepository
    ): TextGenerationRepository

}