package com.codewithmandyal.promptpad.data

import com.codewithmandyal.promptpad.domain.models.HomeFeatures

fun getHomeFeatures():List<HomeFeatures>{
    return mutableListOf(
        HomeFeatures(
            1, "Chat", "Streaming conversations"
        ),
        HomeFeatures(
            2, "Text Generation", "Summarize, rewrite"
        ),

        HomeFeatures(
            3, "Image Vision", "Ask about a photo"
        ),

        HomeFeatures(
            4, "Structured Output", "Extract schema & JSON"
        ),
    )
}