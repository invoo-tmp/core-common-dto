package com.example.cpay.common.dto

// ENTITY_MAPPER: import org.springframework.web.bind.annotation.PostMapping
// ENTITY_MAPPER: import org.springframework.web.bind.annotation.RequestBody
// ENTITY_MAPPER: import org.springframework.web.bind.annotation.RestController
import java.math.BigDecimal
import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import java.time.LocalDateTime
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

// Data class to hold the parsed payment information
// All fields are nullable to gracefully handle missing parameters, though the example provides all.
data class PaymentData(
    val id: String?,
    val orderNumber: String?,
    val orderAmount: BigDecimal?,
    val orderCurrency: String?,
    val orderDescription: String?,
    val orderStatus: String?,
    val type: String?,
    val status: String?,
    val card: String?,
    val rrn: String?,
    val date: LocalDateTime?,
    val hash: String?,
    val cardExpirationDate: YearMonth?,
    val customerName: String?,
    val customerEmail: String?,
    val customerCountry: String?,
    val customerState: String?,
    val customerCity: String?,
    val customerAddress: String?,
    val reason: String?,
    val action: String?,
    val result: String?,
    val orderId: String?,
    val transId: String?,
    val amount: String?,
    val currency: String?,
    val declineReason: String?,
    val redirectUrl: String?,
    val redirectMethod: String?,
    val transDate: String?,
    val redirectParams: Map<String, String> = emptyMap()
)