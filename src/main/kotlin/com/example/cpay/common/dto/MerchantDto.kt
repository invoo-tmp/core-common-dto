package com.example.cpay.common.dto

import com.example.cpay.model.Merchant
import com.example.cpay.model.MerchantStatus
import com.example.cpay.model.VerificationStatus
import java.math.BigDecimal
import java.time.ZonedDateTime
import java.util.UUID

/**
 * Data Transfer Object for Merchant entity.
 * Used for creating and updating merchants.
 */
data class MerchantDto(
    val id: Long? = null,
    val name: String? = null,
    val merchantCode: String? = null,
    val businessName: String? = null,
    val legalName: String? = null,
    val businessIdentifier: String? = null,
    val contactEmail: String? = null,
    val contactPhone: String? = null,
    val address: String? = null,
    val city: String? = null,
    val stateProvince: String? = null,
    val postalCode: String? = null,
    val country: String? = null,
    val businessRegistrationNumber: String? = null,
    val taxId: String? = null,
    val industry: String? = null,
    val monthlyVolumeEstimate: BigDecimal? = null,
    val averageTransactionAmount: BigDecimal? = null,
    val website: String? = null,
    val status: MerchantStatus? = null,
    val verificationStatus: VerificationStatus? = null,
    val activeFlag: Boolean? = null,
    val fraudDetectionEnabled: Boolean? = null,
    val fraudDetectionSettings: Map<String, Any>? = null,
    val metadata: String? = null,
    val brandingConfig: Map<String, Any>? = null,
    val createdAt: ZonedDateTime? = null,
    val updatedAt: ZonedDateTime? = null
) {
    companion object {
        /**
         * Convert a Merchant entity to MerchantDto
         *
         * @param merchant The merchant entity
         * @return MerchantDto
         */
        fun fromEntity(merchant: Merchant): MerchantDto {
            return MerchantDto(
                id = merchant.id,
                name = merchant.name,
                merchantCode = merchant.merchantCode,
                businessName = merchant.businessName,
                legalName = merchant.legalName,
                businessIdentifier = merchant.businessIdentifier,
                contactEmail = merchant.contactEmail,
                contactPhone = merchant.contactPhone,
                address = merchant.address,
                city = merchant.city,
                stateProvince = merchant.stateProvince,
                postalCode = merchant.postalCode,
                country = merchant.country,
                businessRegistrationNumber = merchant.businessRegistrationNumber,
                taxId = merchant.taxId,
                industry = merchant.industry,
                monthlyVolumeEstimate = merchant.monthlyVolumeEstimate,
                averageTransactionAmount = merchant.averageTransactionAmount,
                website = merchant.website,
                status = merchant.status,
                verificationStatus = merchant.verificationStatus,
                activeFlag = merchant.activeFlag,
                fraudDetectionEnabled = merchant.fraudDetectionEnabled,
                fraudDetectionSettings = merchant.fraudDetectionSettings,
                metadata = merchant.metadata,
                brandingConfig = merchant.brandingConfig,
                createdAt = merchant.createdAt,
                updatedAt = merchant.updatedAt
            )
        }
    }
}

/**
 * Response DTO for Merchant entity with additional information.
 * Used for returning complete merchant data to clients.
 */
data class MerchantResponseDto(
    val id: Long,
    val name: String,
    val merchantCode: String,
    val merchantUuid: UUID,
    val businessName: String?,
    val legalName: String?,
    val businessIdentifier: String?,
    val contactEmail: String?,
    val contactPhone: String?,
    val address: String?,
    val city: String?,
    val stateProvince: String?,
    val postalCode: String?,
    val country: String?,
    val businessRegistrationNumber: String?,
    val taxId: String?,
    val industry: String?,
    val monthlyVolumeEstimate: BigDecimal?,
    val averageTransactionAmount: BigDecimal?,
    val website: String?,
    val status: MerchantStatus,
    val verificationStatus: VerificationStatus,
    val activeFlag: Boolean,
    val fraudDetectionEnabled: Boolean,
    val fraudDetectionSettings: Map<String, Any>?,
    val metadata: String?,
    val brandingConfig: Map<String, Any>?,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime
) {
    companion object {
        /**
         * Convert a Merchant entity to MerchantResponseDto
         *
         * @param merchant The merchant entity
         * @return MerchantResponseDto
         */
        fun fromEntity(merchant: Merchant): MerchantResponseDto {
            return MerchantResponseDto(
                id = merchant.id ?: throw IllegalArgumentException("Merchant ID cannot be null"),
                name = merchant.name,
                merchantCode = merchant.merchantCode ?: "MERCHANT_${merchant.id}",
                merchantUuid = merchant.merchantUuid,
                businessName = merchant.businessName,
                legalName = merchant.legalName,
                businessIdentifier = merchant.businessIdentifier,
                contactEmail = merchant.contactEmail,
                contactPhone = merchant.contactPhone,
                address = merchant.address,
                city = merchant.city,
                stateProvince = merchant.stateProvince,
                postalCode = merchant.postalCode,
                country = merchant.country,
                businessRegistrationNumber = merchant.businessRegistrationNumber,
                taxId = merchant.taxId,
                industry = merchant.industry,
                monthlyVolumeEstimate = merchant.monthlyVolumeEstimate,
                averageTransactionAmount = merchant.averageTransactionAmount,
                website = merchant.website,
                status = merchant.status,
                verificationStatus = merchant.verificationStatus,
                activeFlag = merchant.activeFlag,
                fraudDetectionEnabled = merchant.fraudDetectionEnabled,
                fraudDetectionSettings = merchant.fraudDetectionSettings,
                metadata = merchant.metadata,
                brandingConfig = merchant.brandingConfig,
                createdAt = merchant.createdAt,
                updatedAt = merchant.updatedAt
            )
        }
    }
}