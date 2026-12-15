package com.lucasdev.proxi.create_reminder.domain.models

sealed class CreateReminderEvent {
    data class OnChangeTitle(val value: String) : CreateReminderEvent()
    data class OnChangeDescription(val value: String) : CreateReminderEvent()
    data object OnCreateReminder : CreateReminderEvent()
}
