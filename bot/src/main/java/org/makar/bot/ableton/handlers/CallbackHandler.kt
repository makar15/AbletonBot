package org.makar.bot.ableton.handlers

import org.makar.bot.ableton.AbletonBot
import org.makar.bot.ableton.BotConstants
import org.makar.bot.ableton.content.Texts
import org.telegram.telegrambots.meta.api.objects.Update

/**
 * CallbackHandler
 * ├── Обрабатывает нажатия inline-кнопок
 * ├── Делает switch по данным callbackData
 * ├── Отправляет соответствующие тексты через AbletonBot
 */
class CallbackHandler(private val bot: AbletonBot) {

    fun handle(update: Update) {
        if (!update.hasCallbackQuery()) return

        val data = update.callbackQuery.data
        val chatId = update.callbackQuery.message.chatId

        when (data) {
            BotConstants.ABLETON -> bot.sendText(chatId, Texts.ABLETON)
            BotConstants.STUDENTS -> bot.sendText(chatId, Texts.STUDENTS)
            BotConstants.FAQ -> bot.sendText(chatId, Texts.FAQ)
            BotConstants.PAYMENT -> bot.sendText(chatId, Texts.PAYMENT)
            BotConstants.HISTORY -> bot.sendText(chatId, Texts.HISTORY)
        }
    }
}