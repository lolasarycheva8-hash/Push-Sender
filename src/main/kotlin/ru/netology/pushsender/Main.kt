package ru.netology.pushsender

import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message

fun main() {
    val config = SenderConfig.fromEnvironment()
    val data = PushDataFactory().newPost(
        action = config.action,
        content = config.content,
    )

    FirebaseApp.initializeApp()

    val message = buildTokenMessage(
        token = config.token,
        data = data,
    )

    val messageId = FirebaseMessaging.getInstance().send(message)
    println("Сообщение успешно отправлено: $messageId")
}

@Suppress("DEPRECATION")
private fun buildTokenMessage(
    token: String,
    data: Map<String, String>,
): Message = Message.builder()
    .putAllData(data)
    .setToken(token)
    .build()