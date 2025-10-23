package com.example.cpay.common.dto.common

/**
 * Extension functions for the unified BillingInfo
 */

/**
 * Validates that the BillingInfo has the required fields for withdrawal
 * (email and name are required for withdrawals)
 */
fun BillingInfo.validateForWithdrawal(): BillingInfo {
    require(!this.email.isNullOrBlank()) { "Email is required for withdrawal" }
    require(this.hasName()) { "Name is required for withdrawal" }
    return this
}

/**
 * Creates a minimal BillingInfo with just address fields
 * Useful for transaction creation where only address is needed
 */
fun BillingInfo.Companion.addressOnly(
    address: String? = null,
    city: String? = null,
    state: String? = null,
    postalCode: String? = null,
    country: String? = null
): BillingInfo {
    return BillingInfo(
        address = address,
        city = city,
        state = state,
        postalCode = postalCode,
        country = country
    )
}

/**
 * Creates a BillingInfo for withdrawal with required fields
 */
fun BillingInfo.Companion.forWithdrawal(
    email: String,
    name: String,
    address: String? = null,
    city: String? = null,
    state: String? = null,
    postalCode: String? = null,
    country: String? = null,
    phone: String? = null
): BillingInfo {
    return BillingInfo(
        email = email,
        name = name,
        address = address,
        city = city,
        state = state,
        postalCode = postalCode,
        country = country,
        phone = phone
    )
}