package com.dilyara.bot.config

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class BotConfigTest {
    
    @Test
    fun `test bot config creation`() {
        val config = BotConfig(botToken = "test-token")
        
        assertEquals("test-token", config.botToken)
        assertEquals("DilyaraBot", config.botUsername)
    }
    
    @Test
    fun `test bot config with custom username`() {
        val config = BotConfig(botToken = "test-token", botUsername = "CustomBot")
        
        assertEquals("test-token", config.botToken)
        assertEquals("CustomBot", config.botUsername)
    }
}


