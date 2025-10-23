package com.example.cpay.common.dto.enums

/**
 * Merchant status enum
 */
enum class MerchantStatus {
    ACTIVE,
    INACTIVE,
    SUSPENDED,
    PENDING_VERIFICATION
}

/**
 * Verification status enum
 */
enum class VerificationStatus {
    UNVERIFIED,
    PENDING,
    VERIFIED,
    REJECTED
}
