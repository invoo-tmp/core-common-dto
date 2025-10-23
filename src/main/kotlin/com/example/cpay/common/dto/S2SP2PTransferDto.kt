package com.example.cpay.common.dto

import java.math.BigDecimal
import java.time.LocalDateTime

/**
 * DTOs for Server-to-Server P2P Transfer Details API
 */

// Request DTO for S2S P2P transfer details
data class S2SP2PTransferDetailsRequest(
    val transactionId: String,
    val merchantApiKey: String? = null // Optional, can be passed in header
)

// Response DTO for S2S P2P transfer details
data class S2SP2PTransferDetailsResponse(
    val transactionId: String,
    val status: String,
    val amount: BigDecimal,
    val currency: String,
    val paymentFlow: String, // "p2p-transfer"
    val beneficiary: S2SP2PBeneficiaryDetails?,
    val instructions: S2SP2PInstructions?,
    val createdAt: String,
    val expiresAt: String,
    val invoiceId: String? = null
)

// Beneficiary details for S2S response
data class S2SP2PBeneficiaryDetails(
    val pan: String, // Card number to transfer to
    val name: String, // Beneficiary name
    val bankName: String, // Bank name
    val phone: String? = null,
    val accountNumber: String? = null,
    val countryCode: String? = null,
    val countryName: String? = null
)

// Transfer instructions for S2S response
data class S2SP2PInstructions(
    val steps: List<String>,
    val importantNotes: List<String>,
    val supportContact: String? = null,
    val expirationMinutes: Int = 30
)

// Error response for S2S API
data class S2SP2PErrorResponse(
    val error: String,
    val errorCode: String,
    val message: String,
    val timestamp: String = LocalDateTime.now().toString()
)