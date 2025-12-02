package com.dilyara.bot

import com.dilyara.bot.config.BotConfig
import com.dilyara.bot.handlers.DilyaraBot
import org.slf4j.LoggerFactory
import org.telegram.telegrambots.meta.TelegramBotsApi
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession

object DilyaraBotApplication {
    private val logger = LoggerFactory.getLogger(DilyaraBotApplication::class.java)
    
    @JvmStatic
    fun main(args: Array<String>) {
        try {
            val botToken = System.getenv("BOT_TOKEN") 
                ?: throw IllegalStateException("BOT_TOKEN environment variable is not set")
            
            val config = BotConfig(botToken)
            val bot = DilyaraBot(config)
            
            val telegramBotsApi = TelegramBotsApi(DefaultBotSession::class.java)
            telegramBotsApi.registerBot(bot)
            
            logger.info("Dilyara bot has been started successfully!")
        } catch (e: Exception) {
            logger.error("Failed to start bot", e)
            System.exit(1)
        }
    }
}
