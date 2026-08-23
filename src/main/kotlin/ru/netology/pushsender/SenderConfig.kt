package ru.netology.pushsender

data class SenderConfig(
    val token: String,
    val action: String,
    val content: NewPostPushContent,
) {
    companion object {
        fun fromEnvironment(
            environment: Map<String, String> = System.getenv(),
        ): SenderConfig {
            val token = environment.required("FCM_TOKEN")

            return SenderConfig(
                token = token,
                action = environment["PUSH_ACTION"]?.takeIf(String::isNotBlank)
                    ?: "NEW_POST",
                content = NewPostPushContent(
                    userId = environment.longOrDefault("PUSH_USER_ID", 1L),
                    userName = environment["PUSH_USER_NAME"]?.takeIf(String::isNotBlank)
                        ?: "Нетология",
                    postId = environment.longOrDefault("PUSH_POST_ID", 1L),
                    postContent = environment["PUSH_POST_CONTENT"]?.takeIf(String::isNotBlank)
                        ?: "Опубликован новый пост.\nОткройте уведомление, чтобы увидеть весь текст.",
                ),
            )
        }

        private fun Map<String, String>.required(name: String): String =
            get(name)?.takeIf(String::isNotBlank)
                ?: error("Не задана переменная окружения $name")

        private fun Map<String, String>.longOrDefault(
            name: String,
            default: Long,
        ): Long = get(name)?.takeIf(String::isNotBlank)?.toLongOrNull()
            ?: default
    }
}