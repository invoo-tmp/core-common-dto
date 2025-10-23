package com.example.cpay.common.dto

import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.util.UUID

// P2P Transfer Request DTOs

data class P2PTransferRequest(
    @field:NotNull(message = "Session ID is required")
    val sessionId: UUID,
    
    @field:NotNull(message = "Amount is required")
    @field:DecimalMin(value = "0.01", message = "Amount must be at least 0.01")
    val amount: BigDecimal,
    
    @field:NotBlank(message = "Provider code is required")
    val providerCode: String,
    
    val description: String? = null,
    
    // Optional browser fingerprint for fraud detection
    val browserFingerprint: String? = null,
    val fingerprintRequestId: String? = null,
    val browserInfo: String? = null
)

// P2P Transfer Response DTOs

data class P2PTransferResponse(
    val transactionId: String,
    val status: P2PTransferStatus,
    val beneficiary: P2PBeneficiaryInfo? = null,
    val invoiceId: String? = null,
    val message: String? = null
)

data class P2PBeneficiaryInfo(
    val pan: String,
    val name: String,
    val bankName: String,
    val phone: String? = null,
    val accountNumber: String? = null,
    val countryCode: String? = null,
    val countryName: String? = null,
    val countryPhoneCode: String? = null
)

enum class P2PTransferStatus {
    INITIATED,
    PENDING,
    PROCESSING,
    COMPLETED,
    FAILED,
    CANCELLED
}

// P2P Transfer Details for Cashier Display

data class P2PTransferDetails(
    val transactionId: String,
    val amount: BigDecimal,
    val currency: String,
    val status: P2PTransferStatus,
    val beneficiary: P2PBeneficiaryInfo,
    val invoiceId: String,
    val createdAt: String,
    val expiresAt: String? = null,
    val instructions: P2PTransferInstructions? = null
)

data class P2PTransferInstructions(
    val steps: List<String>,
    val importantNotes: List<String>? = null,
    val supportContact: String? = null
)