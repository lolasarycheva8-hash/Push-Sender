package ru.netology.pushsender

data class NewPostPushContent(
    val userId: Long,
    val userName: String,
    val postId: Long,
    val postContent: String,
)