package com.example.cpay.common.dto

import java.time.LocalDateTime

data class CustomerCurrencyDto(
    val currency: String,
    val firstUsedAt: LocalDateTime,
    val lastUsedAt: LocalDateTime,
    val totalSessions: Int,
    val isPrimary: Boolean
)

data class CustomerCurrencyHistoryDto(
    val customerId: String,
    val primaryCurrency: String?,
    val currentCurrency: String,
    val currencies: List<CustomerCurrencyDto>
)