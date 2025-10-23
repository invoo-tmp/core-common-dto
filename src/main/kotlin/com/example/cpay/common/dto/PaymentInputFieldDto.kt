package com.example.cpay.common.dto

import com.example.cpay.model.transaction.PaymentInputField
import com.example.cpay.model.transaction.PaymentInputFieldOption
import com.example.cpay.model.transaction.PaymentInputFieldType

/**
 * DTO for a payment input field option.
 * Used in API responses for payment provider selection and configuration.
 */
data class PaymentInputFieldOptionDto(
    val value: String,
    val display: String
) {
    companion object {
        /**
         * Convert a model option to a DTO.
         * 
         * @param model The model option to convert
         * @return The DTO representation
         */
        fun fromModel(model: PaymentInputFieldOption): PaymentInputFieldOptionDto {
            return PaymentInputFieldOptionDto(
                value = model.value,
                display = model.display
            )
        }
    }
    
    /**
     * Convert this DTO to a model object.
     * 
     * @return The model representation
     */
    fun toModel(): PaymentInputFieldOption {
        return PaymentInputFieldOption(
            value = this.value,
            display = this.display
        )
    }
}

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
) {
    companion object {
        /**
         * Convert a model field to a DTO.
         * 
         * @param model The model field to convert
         * @return The DTO representation
         */
        fun fromModel(model: PaymentInputField): PaymentInputFieldDto {
            return PaymentInputFieldDto(
                fieldName = model.fieldName,
                fieldType = model.fieldType.name,
                label = model.label,
                placeholder = model.placeholder,
                required = model.required,
                validationRegex = model.validationRegex,
                maxLength = model.maxLength,
                options = model.options?.map { PaymentInputFieldOptionDto.fromModel(it) },
                group = model.group,
                secure = model.secure
            )
        }
    }
    
    /**
     * Convert this DTO to a model object.
     * 
     * @return The model representation
     */
    fun toModel(): PaymentInputField {
        return PaymentInputField(
            fieldName = this.fieldName,
            fieldType = PaymentInputFieldType.valueOf(this.fieldType),
            label = this.label,
            placeholder = this.placeholder,
            required = this.required,
            validationRegex = this.validationRegex,
            maxLength = this.maxLength,
            options = this.options?.map { it.toModel() },
            group = this.group,
            secure = this.secure
        )
    }
}