package com.example.cpay.common.dto

import com.example.cpay.model.cashier.CashierPSP
import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.databind.JsonNode
import java.math.BigDecimal

/**
 * DTOs for Cashier V2 Payment Service Provider configuration
 */

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2PspConfigDto(
    val deposit: CashierV2ModeConfig,
    val withdrawal: CashierV2ModeConfig,
    val providers: Map<String, CashierV2ProviderDto>
)

data class CashierV2ModeConfig(
    val categories: Map<String, CashierV2Category>,
    val recommended: List<String>? = null // List of recommended provider IDs
)

data class CashierV2Category(
    val title: String,
    val providers: List<String>
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2ProviderDto(
    val id: Long? = null,
    val name: String,
    val type: String,
    val limits: CashierV2Limits,
    val quickAmounts: List<BigDecimal>? = null,
    val logo: CashierV2Logo,
    val paymentFlow: String,
    val bankDetails: CashierV2BankDetails? = null,
    val cryptoDetails: CashierV2CryptoDetails? = null,
    val redirectUrl: String? = null,
    val apmFields: List<String>? = null,
    val requiredFields: List<String>? = null,
    val dynamicFields: List<CashierV2DynamicField>? = null,
    val dynamicFieldsDeposit: List<CashierV2DynamicField>? = null
)

data class CashierV2Limits(
    val min: BigDecimal,
    val max: BigDecimal,
    val currency: String? = null
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2Logo(
    val type: String, // "text", "icon", "symbol"
    val content: String? = null,
    val svg: String? = null,
    val className: String? = null,
    val style: String? = null
)

data class CashierV2BankDetails(
    val bankName: String,
    val accountNumber: String,
    val accountHolder: String
)

data class CashierV2CryptoDetails(
    val currency: String,
    val network: String,
    val address: String? = null
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class CashierV2DynamicField(
    val fieldName: String,
    val label: String,
    val fieldType: String,  // TEXT, EMAIL, NUMBER, DATE, SELECT, CHECKBOX
    val required: Boolean = true,
    val placeholder: String? = null,
    val validationRegex: String? = null,
    val minLength: Int? = null,
    val maxLength: Int? = null,
    val options: List<CashierV2FieldOption>? = null,
    val group: String? = null,  // CARD_DETAILS, CUSTOMER_DETAILS, BILLING_ADDRESS
    val secure: Boolean = false  // For sensitive fields like CVV
)

data class CashierV2FieldOption(
    val value: String,
    val label: String
)

/**
 * Extension to convert payment provider to cashier v2 format
 */
fun PaymentProviderResponse.toCashierV2Provider(
    cashierPsp: CashierPSP? = null,
    sessionCurrency: String? = null,
    isWithdrawal: Boolean = false
): CashierV2ProviderDto {
    // Parse configuration details to determine provider type and flow
    val config = this.parseConfig()
    // Use the actual type from the provider entity if available, otherwise fallback to guessing
    val providerType = this.type ?: config?.get("providerType")?.asText() ?: determineProviderType(this.code)
    val paymentFlow = config?.get("paymentFlow")?.asText() ?: determinePaymentFlow(providerType)
    
    // Extract limits - prefer currency-specific limits from CashierPSP if available
    val (minLimit, maxLimit) = if (cashierPsp != null && sessionCurrency != null) {
        var currencyMinLimit: Double?
        var currencyMaxLimit: Double?
        
        if (isWithdrawal) {
            // Use withdrawal-specific limits if this is for withdrawal
            val withdrawalMinLimits = cashierPsp.getParsedWithdrawalCurrencyMinLimits()
            val withdrawalMaxLimits = cashierPsp.getParsedWithdrawalCurrencyMaxLimits()
            
            currencyMinLimit = withdrawalMinLimits?.get(sessionCurrency)?.toDouble()
            currencyMaxLimit = withdrawalMaxLimits?.get(sessionCurrency)?.toDouble()
            
            // If withdrawal-specific limits are not available, fall back to deposit limits
            if (currencyMinLimit == null || currencyMaxLimit == null) {
                val depositMinLimits = cashierPsp.getParsedCurrencyMinLimits()
                val depositMaxLimits = cashierPsp.getParsedCurrencyMaxLimits()
                
                currencyMinLimit = currencyMinLimit ?: depositMinLimits?.get(sessionCurrency)?.toDouble()
                currencyMaxLimit = currencyMaxLimit ?: depositMaxLimits?.get(sessionCurrency)?.toDouble()
            }
        } else {
            // Use deposit limits
            val minLimits = cashierPsp.getParsedCurrencyMinLimits()
            val maxLimits = cashierPsp.getParsedCurrencyMaxLimits()
            
            currencyMinLimit = minLimits?.get(sessionCurrency)?.toDouble()
            currencyMaxLimit = maxLimits?.get(sessionCurrency)?.toDouble()
        }
        
        // Use currency-specific limits if available, otherwise fall back to config or defaults
        Pair(
            currencyMinLimit ?: config?.get("minAmount")?.asDouble() ?: 1000.0,
            currencyMaxLimit ?: config?.get("maxAmount")?.asDouble() ?: 1000000.0
        )
    } else {
        // Fall back to config values or defaults
        Pair(
            config?.get("minAmount")?.asDouble() ?: 1000.0,
            config?.get("maxAmount")?.asDouble() ?: 1000000.0
        )
    }
    val limitCurrency = sessionCurrency ?: config?.get("limitCurrency")?.asText()
    
    // Generate quick amounts
    val quickAmounts = generateQuickAmounts(minLimit, maxLimit)
    
    // Create logo based on provider
    val logo = createLogo(this.name, this.code, this.iconUrl)
    
    // Extract additional details based on type
    val bankDetails = if (providerType.contains("bank")) {
        CashierV2BankDetails(
            bankName = this.name,
            accountNumber = config?.get("accountNumber")?.asText() ?: "XXXX XXXX XXXX XXXX",
            accountHolder = config?.get("accountHolder")?.asText() ?: "Payment Service Ltd"
        )
    } else null
    
    val cryptoDetails = if (providerType.contains("crypto")) {
        CashierV2CryptoDetails(
            currency = config?.get("cryptoCurrency")?.asText() ?: extractCryptoCurrency(this.code),
            network = config?.get("cryptoNetwork")?.asText() ?: extractCryptoNetwork(this.code),
            address = config?.get("cryptoAddress")?.asText()
        )
    } else null
    
    val redirectUrl = if (paymentFlow.contains("redirect")) {
        config?.get("redirectUrl")?.asText() ?: this.baseUrl
    } else null
    
    val apmFields = if (providerType == "apm") {
        this.requiredInputFields?.map { it.fieldName } ?: listOf("email")
    } else null
    
    val requiredFields = if (this.supportsWithdrawal) {
        this.requiredInputFields?.map { it.fieldName } ?: determineRequiredFields(providerType)
    } else null
    
    // Convert required input fields to dynamic fields with full details
    val dynamicFields = this.requiredInputFields?.map { field ->
        CashierV2DynamicField(
            fieldName = field.fieldName,
            label = field.label,
            fieldType = field.fieldType,
            required = field.required,
            placeholder = field.placeholder,
            validationRegex = field.validationRegex,
            minLength = null,
            maxLength = field.maxLength,
            options = field.options?.map { option ->
                CashierV2FieldOption(
                    value = option.value,
                    label = option.display
                )
            },
            group = field.group,
            secure = field.secure
        )
    }
    // Convert required input fields to dynamic fields with full details
    val dynamicFieldsDeposit = this.requiredInputFieldsDeposit?.map { field ->
        CashierV2DynamicField(
            fieldName = field.fieldName,
            label = field.label,
            fieldType = field.fieldType,
            required = field.required,
            placeholder = field.placeholder,
            validationRegex = field.validationRegex,
            minLength = null,
            maxLength = field.maxLength,
            options = field.options?.map { option ->
                CashierV2FieldOption(
                    value = option.value,
                    label = option.display
                )
            },
            group = field.group,
            secure = field.secure
        )
    }
    
    return CashierV2ProviderDto(
        id = this.id,
        name = this.name,
        type = providerType,
        limits = CashierV2Limits(
            min = BigDecimal.valueOf(minLimit),
            max = BigDecimal.valueOf(maxLimit),
            currency = limitCurrency
        ),
        quickAmounts = quickAmounts,
        logo = logo,
        paymentFlow = paymentFlow,
        bankDetails = bankDetails,
        cryptoDetails = cryptoDetails,
        redirectUrl = redirectUrl,
        apmFields = apmFields,
        requiredFields = requiredFields,
        dynamicFields = dynamicFields,
        dynamicFieldsDeposit =  dynamicFieldsDeposit
    )
}

// Helper functions

private fun PaymentProviderResponse.parseConfig(): JsonNode? {
    // This would parse the configuration details JSON
    // For now, returning null - actual implementation would use Jackson
    return null
}

private fun determineProviderType(code: String): String {
    return when {
        code.contains("bank", ignoreCase = true) -> if (code.contains("withdraw")) "bank-withdraw" else "p2p-bank"
        code.contains("card", ignoreCase = true) || 
        code.contains("visa", ignoreCase = true) || 
        code.contains("mastercard", ignoreCase = true) ||
        code.contains("h2h", ignoreCase = true) -> if (code.contains("withdraw")) "card-withdraw" else "card"
        code.contains("crypto", ignoreCase = true) || 
        code.contains("bitcoin", ignoreCase = true) || 
        code.contains("ethereum", ignoreCase = true) || 
        code.contains("usdt", ignoreCase = true) -> if (code.contains("withdraw")) "crypto-withdraw" else "crypto"
        code.contains("paypal", ignoreCase = true) || 
        code.contains("skrill", ignoreCase = true) || 
        code.contains("neteller", ignoreCase = true) -> if (code.contains("withdraw")) "apm-withdraw" else "apm"
        else -> "p2p-redirect"
    }
}

private fun determinePaymentFlow(providerType: String): String {
    return when {
        providerType == "p2p" -> "p2p-transfer"
        providerType.contains("bank") -> "bank-transfer"
        providerType.contains("card") -> "card-input"
        providerType.contains("crypto") -> if (providerType.contains("withdraw")) "crypto-address-input" else "crypto-transfer"
        providerType.contains("redirect") -> "redirect"
        providerType == "apm" -> "apm-form"
        providerType == "apm-withdraw" -> "apm-form"
        else -> "redirect"
    }
}

private fun generateQuickAmounts(min: Double, max: Double): List<BigDecimal> {
    val range = max - min
    val step = range / 5
    
    return listOf(
        BigDecimal.valueOf(min + step),
        BigDecimal.valueOf(min + step * 2),
        BigDecimal.valueOf(min + step * 3),
        BigDecimal.valueOf(min + step * 4)
    ).map { it.setScale(0, java.math.RoundingMode.HALF_UP) }
}

private fun createLogo(name: String, code: String, iconUrl: String? = null): CashierV2Logo {
    // If an icon URL is provided, use it
    if (!iconUrl.isNullOrBlank()) {
        return CashierV2Logo(
            type = "icon",
            content = iconUrl,
            className = "logo-${code.lowercase()}"
        )
    }
    
    // Otherwise, fall back to the existing logic
    return when (code.lowercase()) {
        "visa" -> CashierV2Logo(
            type = "text",
            content = "VISA",
            style = "background: #1a1f71; border-radius: 4px; color: white; font-weight: 700; font-size: 10px; padding: 4px 8px;"
        )
        "mastercard" -> CashierV2Logo(
            type = "text",
            content = "MC",
            style = "background: #eb001b; border-radius: 4px; color: white; font-weight: 700; font-size: 10px; padding: 4px 8px;"
        )
        "bitcoin", "btc" -> CashierV2Logo(
            type = "symbol",
            content = "₿",
            style = "background: #f7931a; border-radius: 50%; color: white; font-weight: 700; font-size: 14px;"
        )
        "ethereum", "eth" -> CashierV2Logo(
            type = "symbol",
            content = "Ξ",
            style = "background: #627eea; border-radius: 50%; color: white; font-weight: 700; font-size: 14px;"
        )
        else -> CashierV2Logo(
            type = "text",
            content = name.take(3).uppercase(),
            className = "logo-${code.lowercase()}"
        )
    }
}

private fun extractCryptoCurrency(code: String): String {
    return when {
        code.contains("bitcoin", ignoreCase = true) || code.contains("btc", ignoreCase = true) -> "BTC"
        code.contains("ethereum", ignoreCase = true) || code.contains("eth", ignoreCase = true) -> "ETH"
        code.contains("tether", ignoreCase = true) || code.contains("usdt", ignoreCase = true) -> "USDT"
        code.contains("usdc", ignoreCase = true) -> "USDC"
        code.contains("bnb", ignoreCase = true) -> "BNB"
        else -> "CRYPTO"
    }
}

private fun extractCryptoNetwork(code: String): String {
    return when {
        code.contains("bitcoin", ignoreCase = true) -> "Bitcoin"
        code.contains("ethereum", ignoreCase = true) -> "Ethereum"
        code.contains("trc20", ignoreCase = true) -> "TRC20"
        code.contains("erc20", ignoreCase = true) -> "ERC20"
        code.contains("bnb", ignoreCase = true) -> "BNB Smart Chain"
        else -> "Blockchain"
    }
}

private fun determineRequiredFields(providerType: String): List<String> {
    return when {
        providerType.contains("card") -> listOf("cardNumber", "cardHolder")
        providerType.contains("bank") -> listOf("accountNumber", "accountHolder", "bankBik")
        providerType.contains("crypto") -> listOf("walletAddress")
        providerType.contains("apm") -> listOf("email", "accountId")
        else -> emptyList()
    }
}