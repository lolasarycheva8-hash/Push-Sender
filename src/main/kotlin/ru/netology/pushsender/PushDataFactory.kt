package ru.netology.pushsender

import com.google.gson.Gson

class PushDataFactory(
    private val gson: Gson = Gson(),
) {
    fun newPost(
        action: String,
        content: NewPostPushContent,
    ): Map<String, String> = mapOf(
        ACTION_KEY to action,
        CONTENT_KEY to gson.toJson(content),
    )

    companion object {
        const val ACTION_KEY = "action"
        const val CONTENT_KEY = "content"
    }
}