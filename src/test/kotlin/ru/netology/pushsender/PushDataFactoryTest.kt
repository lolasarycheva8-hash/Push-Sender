package ru.netology.pushsender

import com.google.gson.Gson
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PushDataFactoryTest {
    private val gson = Gson()
    private val factory = PushDataFactory(gson)

    @Test
    fun `new post payload contains action and serialized content`() {
        val content = NewPostPushContent(
            userId = 7,
            userName = "Ирина",
            postId = 42,
            postContent = "Первая строка\nВторая строка",
        )

        val data = factory.newPost(
            action = "NEW_POST",
            content = content,
        )

        assertEquals("NEW_POST", data[PushDataFactory.ACTION_KEY])
        assertEquals(
            content,
            gson.fromJson(
                data.getValue(PushDataFactory.CONTENT_KEY),
                NewPostPushContent::class.java,
            ),
        )
    }
}