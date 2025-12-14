package org.makar.bot.ableton.menu

import org.makar.bot.ableton.BotConstants
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton

/**
 * MenuFactory
 * ├── Создает inline клавиатуры
 * ├── Главная клавиатура вынесена отдельно
 * ├── Вспомогательная функция button для быстрого создания кнопки
 */
object MenuFactory {

    fun mainMenu(): InlineKeyboardMarkup {
        return InlineKeyboardMarkup(
            listOf(
                listOf(button("🎧 Ableton качалка", BotConstants.ABLETON)),
                listOf(button("🎼 Ученики", BotConstants.STUDENTS)),
                listOf(button("❓ FAQ", BotConstants.FAQ)),
                listOf(button("💳 Реквизиты", BotConstants.PAYMENT)),
                listOf(button("📖 История", BotConstants.HISTORY))
            )
        )
    }

    private fun button(text: String, data: String) =
        InlineKeyboardButton(text).apply { callbackData = data }
}
