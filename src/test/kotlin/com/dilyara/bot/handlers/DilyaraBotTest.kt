package com.dilyara.bot.handlers

import com.dilyara.bot.config.BotConfig
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.telegram.telegrambots.meta.api.objects.Chat
import org.telegram.telegrambots.meta.api.objects.Message
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.api.objects.User

class DilyaraBotTest {
    
    private lateinit var bot: DilyaraBot
    private lateinit var config: BotConfig
    
    @BeforeEach
    fun setUp() {
        config = BotConfig(botToken = "test-token", botUsername = "TestBot")
        bot = DilyaraBot(config)
    }
    
    @Test
    fun `test bot username`() {
        assertEquals("TestBot", bot.botUsername)
    }
    
    @Test
    fun `test bot token`() {
        assertEquals("test-token", bot.botToken)
    }
    
    @Test
    fun `test create update with message`() {
        val update = createUpdateWithText("/start")
        assertNotNull(update)
        assertTrue(update.hasMessage())
        assertTrue(update.message.hasText())
        assertEquals("/start", update.message.text)
    }
    
    @Test
    fun `test create update with help command`() {
        val update = createUpdateWithText("/help")
        assertNotNull(update)
        assertEquals("/help", update.message.text)
    }
    
    @Test
    fun `test create update with echo command`() {
        val update = createUpdateWithText("/echo Привет, мир!")
        assertNotNull(update)
        assertTrue(update.message.text.startsWith("/echo "))
    }
    
    private fun createUpdateWithText(text: String): Update {
        val update = Update()
        val message = Message()
        val chat = Chat()
        val user = User()
        
        user.id = 12345L
        user.firstName = "Test"
        user.isBot = false
        
        chat.id = 12345L
        chat.type = "private"
        
        message.messageId = 1
        message.text = text
        message.chat = chat
        message.from = user
        
        update.message = message
        update.updateId = 1
        
        return update
    }
}


