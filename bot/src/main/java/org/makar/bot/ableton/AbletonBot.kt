package org.makar.bot.ableton

import org.makar.bot.ableton.handlers.CallbackHandler
import org.makar.bot.ableton.menu.MenuFactory.mainMenu
import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.Update

/**
 * AbletonBot
 * ├── Основной класс бота
 * ├── Принимает обновления от Telegram
 * ├── Делегирует обработку сообщений и кнопок
 * ├── Инкапсулирует методы отправки текста и меню
 */
class AbletonBot : TelegramLongPollingBot() {

    private val callbackHandler = CallbackHandler(this)

    override fun getBotToken() = BotConfig.TOKEN
    override fun getBotUsername() = BotConfig.USERNAME

    override fun onUpdateReceived(update: Update) {
        when {
            update.hasMessage() && update.message.hasText() -> handleMessage(update)
            update.hasCallbackQuery() -> callbackHandler.handle(update)
        }
    }

    private fun handleMessage(update: Update) {
        val message = update.message
        when (message.text) {
            BotConstants.START -> sendMenu(message.chatId)
        }
    }

    fun sendText(chatId: Long, text: String) {
        execute(SendMessage(chatId.toString(), text))
    }

    fun sendMenu(chatId: Long) {
        val msg = SendMessage(chatId.toString(), "Выбери раздел 👇")
        msg.replyMarkup = mainMenu()
        execute(msg)
    }
}
