package com.dilyara.bot.handlers

import com.dilyara.bot.config.BotConfig
import org.slf4j.LoggerFactory
import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.exceptions.TelegramApiException

class DilyaraBot(private val config: BotConfig) : TelegramLongPollingBot() {

    private val logger = LoggerFactory.getLogger(DilyaraBot::class.java)

    override fun getBotUsername(): String = config.botUsername

    override fun getBotToken(): String = config.botToken

    override fun onUpdateReceived(update: Update) {
        if (update.hasMessage() && update.message.hasText()) {
            val message = update.message
            val chatId = message.chatId.toString()
            val text = message.text

            logger.info("Received message from chat $chatId: $text")

            when {
                text == "/start" -> sendMessage(chatId, "Привет, я бот Диляры! Отправь /help для списка команд.")
                text == "/help" -> sendMessage(chatId, """
                    Доступные команды:
                    /start - Начать работу с ботом
                    /help - Показать это сообщение
                    /echo <текст> - Повторить ваш текст
                """.trimIndent())
                text.startsWith("/echo ") -> {
                    val echoText = text.substringAfter("/echo ")
                    sendMessage(chatId, "$echoText")
                }
                else -> sendMessage(chatId, "Я получил ваше сообщение: $text")
            }
        }
    }

    private fun sendMessage(chatId: String, text: String) {
        val message = SendMessage.builder()
            .chatId(chatId)
            .text(text)
            .build()

        try {
            execute(message)
            logger.debug("Sent message to chat $chatId")
        } catch (e: TelegramApiException) {
            logger.error("Failed to send message to chat $chatId", e)
        }
    }
}
