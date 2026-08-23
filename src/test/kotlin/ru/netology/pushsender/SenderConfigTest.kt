package ru.netology.pushsender

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class SenderConfigTest {
    @Test
    fun `reads custom message from environment`() {
        val config = SenderConfig.fromEnvironment(
            mapOf(
                "FCM_TOKEN" to "test-token",
                "PUSH_ACTION" to "NEW_POST",
                "PUSH_USER_ID" to "5",
                "PUSH_USER_NAME" to "Анна",
                "PUSH_POST_ID" to "12",
                "PUSH_POST_CONTENT" to "Текст поста",
            ),
        )

        assertEquals("test-token", config.token)
        assertEquals("NEW_POST", config.action)
        assertEquals(5, config.content.userId)
        assertEquals("Анна", config.content.userName)
        assertEquals(12, config.content.postId)
        assertEquals("Текст поста", config.content.postContent)
    }

    @Test
    fun `fails when token is missing`() {
        assertThrows(IllegalStateException::class.java) {
            SenderConfig.fromEnvironment(emptyMap())
        }
    }
}