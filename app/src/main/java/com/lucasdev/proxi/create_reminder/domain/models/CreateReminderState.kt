package com.lucasdev.proxi.create_reminder.domain.models

data class CreateReminderState(
    val title: String,
    val isTitleValid: Boolean,
    val description: String,
    val isLoading: Boolean
)
