package com.example.cpay.common.dto.common

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.*

/**
 * Unified billing information DTO that can be used across different contexts
 * All fields are optional to maintain backward compatibility
 * 
 * This DTO unifies the billing information handling across:
 * - Transaction creation (payment billing info)
 * - Withdrawal operations (recipient billing details)
 * - Cashier sessions (customer details)
 */
@Schema(description = "Unified billing information for customers")
data class BillingInfo(
    @field:Email(message = "Invalid email format")
    @field:Size(max = 255, message = "Email cannot exceed 255 characters")
    @Schema(description = "Email address", example = "customer@example.com")
    val email: String? = null,
    
    @field:Size(max = 255, message = "Name cannot exceed 255 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "Name cannot contain HTML tags")
    @Schema(description = "Full name (use this OR firstName/lastName)", example = "John Doe")
    val name: String? = null,
    
    @field:Size(max = 100, message = "First name cannot exceed 100 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "First name cannot contain HTML tags")
    @Schema(description = "First name (use with lastName)", example = "John")
    val firstName: String? = null,
    
    @field:Size(max = 100, message = "Last name cannot exceed 100 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "Last name cannot contain HTML tags")
    @Schema(description = "Last name (use with firstName)", example = "Doe")
    val lastName: String? = null,
    
    @field:Size(max = 255, message = "Address cannot exceed 255 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "Address cannot contain HTML tags")
    @Schema(description = "Street address", example = "123 Main Street")
    val address: String? = null,
    
    @field:Size(max = 100, message = "City cannot exceed 100 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "City cannot contain HTML tags")
    @Schema(description = "City name", example = "New York")
    val city: String? = null,
    
    @field:Size(max = 100, message = "State cannot exceed 100 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "State cannot contain HTML tags")
    @Schema(description = "State or province", example = "NY")
    val state: String? = null,
    
    @field:Size(max = 20, message = "Postal code cannot exceed 20 characters")
    @field:Pattern(regexp = "^[^<>]*$", message = "Postal code cannot contain HTML tags")
    @Schema(description = "Postal or ZIP code", example = "10001")
    val postalCode: String? = null,
    
    @field:Size(min = 2, max = 3, message = "Country must be a 2 or 3-letter ISO country code")
    @field:Pattern(regexp = "^[A-Za-z]{2,3}$", message = "Country must be a 2 or 3-letter ISO country code")
    @Schema(description = "ISO country code (2 or 3 letters)", example = "US")
    val country: String? = null,
    
    @field:Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Invalid phone number format (E.164)")
    @Schema(description = "Phone number in E.164 format", example = "+12125551234")
    val phone: String? = null
) {
    /**
     * Computed property that returns the full name
     * Prioritizes 'name' field, falls back to firstName + lastName
     */
    @get:Schema(hidden = true)
    val fullName: String?
        get() = when {
            !name.isNullOrBlank() -> name
            !firstName.isNullOrBlank() || !lastName.isNullOrBlank() -> 
                "${firstName ?: ""} ${lastName ?: ""}".trim().ifBlank { null }
            else -> null
        }
    
    /**
     * Validates that at least one name field is provided
     */
    fun hasName(): Boolean = !fullName.isNullOrBlank()
    
    /**
     * Validates that email is provided
     */
    fun hasEmail(): Boolean = !email.isNullOrBlank()
    
    /**
     * Converts to a simple map for backward compatibility
     * Only includes non-null values
     */
    fun toMap(): Map<String, String> {
        return mutableMapOf<String, String>().apply {
            email?.let { put("email", it) }
            fullName?.let { put("name", it) }
            firstName?.let { put("firstName", it) }
            lastName?.let { put("lastName", it) }
            address?.let { put("address", it) }
            city?.let { put("city", it) }
            state?.let { put("state", it) }
            postalCode?.let { put("postalCode", it) }
            country?.let { put("country", it) }
            phone?.let { put("phone", it) }
        }
    }
    
    /**
     * Converts to a map suitable for transaction billing info
     * Uses only the address-related fields
     */
    fun toBillingAddressMap(): Map<String, String> {
        return mutableMapOf<String, String>().apply {
            address?.let { put("address", it) }
            city?.let { put("city", it) }
            state?.let { put("state", it) }
            postalCode?.let { put("postalCode", it) }
            country?.let { put("country", it) }
        }
    }
    
    companion object {
        /**
         * Creates BillingInfo from a generic map (useful for dynamic forms)
         */
        fun fromMap(map: Map<String, String?>): BillingInfo {
            return BillingInfo(
                email = map["email"],
                name = map["name"],
                firstName = map["firstName"],
                lastName = map["lastName"],
                address = map["address"],
                city = map["city"],
                state = map["state"],
                postalCode = map["postalCode"],
                country = map["country"],
                phone = map["phone"]
            )
        }
    }
}