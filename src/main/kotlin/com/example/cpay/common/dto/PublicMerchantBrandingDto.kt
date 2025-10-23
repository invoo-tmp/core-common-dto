package com.example.cpay.common.dto

/**
 * Public DTO for merchant branding information.
 * Used for public endpoints that don't require authentication.
 */
data class PublicMerchantBrandingDto(
    val merchantName: String,
    val brandingConfig: Map<String, Any>,
    val brandingConfigV2: Map<String, Any>
)