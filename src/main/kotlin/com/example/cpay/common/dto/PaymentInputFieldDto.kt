package com.example.cpay.common.dto

import com.example.cpay.common.dto.enums.PaymentInputFieldType

/**
 * Data class representing an option for a SELECT type input field.
 */
data class PaymentInputFieldOption(
    val value: String,
    val display: String
)

/**
 * Data class representing a dynamic input field configuration for payment providers.
 */
data class PaymentInputField(
    val fieldName: String,
    val fieldType: PaymentInputFieldType,
    val label: String,
    val placeholder: String? = null,
    val required: Boolean = true,
    val validationRegex: String? = null,
    val maxLength: Int? = null,
    val options: List<PaymentInputFieldOption>? = null,
    val group: String? = null,
    val secure: Boolean = false
)

/**
 * DTO for a payment input field option.
 * Used in API responses for payment provider selection and configuration.
 */
data class PaymentInputFieldOptionDto(
    val value: String,
    val display: String
)

/**
 * DTO for a payment input field.
 * Used in API responses for payment provider selection and configuration.
 */
data class PaymentInputFieldDto(
    val fieldName: String,
    val fieldType: String,
    val label: String,
    val placeholder: String? = null,
    val required: Boolean = true,
    val validationRegex: String? = null,
    val maxLength: Int? = null,
    val options: List<PaymentInputFieldOptionDto>? = null,
    val group: String? = null,
    val secure: Boolean = false
)
