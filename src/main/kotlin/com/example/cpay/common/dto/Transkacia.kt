package com.example.cpay.common.dto

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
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
) {
    companion object {
        // Define date formatters for parsing date strings
        private val DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        private val YEAR_MONTH_FORMATTER = DateTimeFormatter.ofPattern("MM/yyyy")

        // Function to parse the query string into a PaymentData object
        fun fromString(queryString: String): PaymentData {
            // Split the query string into key-value pairs and decode them
            val params = queryString.split('&').mapNotNull {
                val parts = it.split('=', limit = 2)
                if (parts.size == 2) {
                    val key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8.name())
                    val value = URLDecoder.decode(parts[1], StandardCharsets.UTF_8.name())
                    key to value
                } else {
                    null // Ignore malformed pairs
                }
            }.toMap()

            // Helper function to safely get and convert a parameter
            fun <T> getParam(key: String, converter: (String) -> T?): T? {
                return params[key]?.let {
                    try {
                        converter(it)
                    } catch (e: Exception) {
                        // Log parsing errors or handle them as needed
                        println("Error parsing parameter '$key' with value '$it': ${e.message}")
                        null
                    }
                }
            }

            // Extract redirect_params from query string
            val redirectParamsMap = params.filter { (key, _) ->
                key.startsWith("redirect_params[") && key.endsWith("]")
            }.mapKeys { (key, _) ->
                // Extract the parameter name from redirect_params[name]
                key.substringAfter("redirect_params[").substringBefore("]")
            }

            // Construct and return the PaymentData object
            return PaymentData(
                id = getParam("id") { it },
                orderNumber = getParam("order_number") { it },
                orderAmount = getParam("order_amount") { BigDecimal(it) },
                orderCurrency = getParam("order_currency") { it },
                orderDescription = getParam("order_description") { it },
                orderStatus = getParam("order_status") { it },
                type = getParam("type") { it },
                status = getParam("status") { it },
                card = getParam("card") { it },
                rrn = getParam("rrn") { it },
                date = getParam("date") { LocalDateTime.parse(it, DATE_TIME_FORMATTER) },
                hash = getParam("hash") { it },
                cardExpirationDate = getParam("card_expiration_date") { YearMonth.parse(it, YEAR_MONTH_FORMATTER) },
                customerName = getParam("customer_name") { it },
                customerEmail = getParam("customer_email") { it },
                customerCountry = getParam("customer_country") { it },
                customerState = getParam("customer_state") { it },
                customerCity = getParam("customer_city") { it },
                customerAddress = getParam("customer_address") { it },
                reason = getParam("reason") { it },
                action = getParam("action") { it },
                result = getParam("result") { it },
                orderId = getParam("order_id") { it },
                transId = getParam("trans_id") { it },
                amount = getParam("amount") { it },
                currency = getParam("currency") { it },
                declineReason = getParam("decline_reason") { it },
                redirectUrl = getParam("redirect_url") { it },
                redirectMethod = getParam("redirect_method") { it },
                transDate = getParam("trans_date") { it },
                redirectParams = redirectParamsMap
            )
        }
    }
}