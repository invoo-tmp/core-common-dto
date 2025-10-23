package com.example.cpay.common.dto.enums

/**
 * Risk level enum
 */
enum class RiskLevel {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}

/**
 * Verification type enum
 */
enum class VerificationType {
    IDENTITY,           // Basic identity verification
    ADDRESS,           // Address verification
    DOCUMENT,          // Document verification (passport, ID)
    FINANCIAL,         // Financial verification (bank account)
    ENHANCED,          // Enhanced due diligence
    BIOMETRIC,         // Biometric verification
    PEP_SCREENING,     // Politically exposed person screening
    SANCTIONS_CHECK    // Sanctions list screening
}

/**
 * Verification level enum
 */
enum class VerificationLevel {
    BASIC,             // Basic verification (email, phone)
    STANDARD,          // Standard KYC (identity + address)
    ENHANCED,          // Enhanced KYC (additional checks)
    FULL               // Full verification (all checks)
}

/**
 * Activity type enum
 */
enum class ActivityType {
    // Account activities
    ACCOUNT_CREATED,
    ACCOUNT_UPDATED,
    ACCOUNT_VERIFIED,
    ACCOUNT_SUSPENDED,
    ACCOUNT_BLOCKED,
    ACCOUNT_REACTIVATED,
    ACCOUNT_CLOSED,

    // Transaction activities
    TRANSACTION_INITIATED,
    TRANSACTION_COMPLETED,
    TRANSACTION_FAILED,
    TRANSACTION_REFUNDED,
    TRANSACTION_DISPUTED,

    // Payment method activities
    PAYMENT_METHOD_ADDED,
    PAYMENT_METHOD_REMOVED,
    PAYMENT_METHOD_UPDATED,
    PAYMENT_METHOD_VERIFIED,
    PAYMENT_METHOD_FAILED,

    // Security activities
    LOGIN_SUCCESS,
    LOGIN_FAILED,
    PASSWORD_CHANGED,
    TWO_FACTOR_ENABLED,
    TWO_FACTOR_DISABLED,
    SUSPICIOUS_ACTIVITY,
    FRAUD_DETECTED,

    // Verification activities
    VERIFICATION_STARTED,
    VERIFICATION_COMPLETED,
    VERIFICATION_FAILED,
    DOCUMENT_UPLOADED,
    DOCUMENT_REJECTED,

    // Risk activities
    RISK_SCORE_CHANGED,
    RISK_LEVEL_CHANGED,
    FRAUD_FLAG_ADDED,
    FRAUD_FLAG_REMOVED,

    // Communication activities
    EMAIL_SENT,
    SMS_SENT,
    NOTIFICATION_SENT,
    COMMUNICATION_PREFERENCE_UPDATED,

    // Session activities
    SESSION_STARTED,
    SESSION_ENDED,
    SESSION_EXPIRED,

    // Support activities
    SUPPORT_TICKET_CREATED,
    SUPPORT_TICKET_RESOLVED,
    NOTE_ADDED
}

/**
 * Activity category enum
 */
enum class ActivityCategory {
    ACCOUNT,
    TRANSACTION,
    PAYMENT_METHOD,
    SECURITY,
    VERIFICATION,
    RISK,
    COMMUNICATION,
    SESSION,
    SUPPORT,
    SYSTEM
}

/**
 * Incident type enum for fraud incidents
 */
enum class IncidentType {
    CARD_FRAUD,               // Stolen/compromised card
    ACCOUNT_TAKEOVER,         // Account hijacking
    IDENTITY_THEFT,           // Identity fraud
    FRIENDLY_FRAUD,           // Chargeback fraud
    PAYMENT_FRAUD,            // General payment fraud
    SYNTHETIC_IDENTITY,       // Synthetic identity fraud
    MONEY_LAUNDERING,         // AML violation
    VELOCITY_BREACH,          // Velocity limit breach
    BEHAVIORAL_ANOMALY,       // Unusual behavior pattern
    DEVICE_FRAUD,             // Device fingerprint mismatch
    LOCATION_FRAUD,           // Geographic anomaly
    BOT_ATTACK,               // Automated attack
    SOCIAL_ENGINEERING,       // Social engineering attempt
    COLLUSION,                // Multiple account collusion
    OTHER
}

/**
 * Incident severity enum
 */
enum class IncidentSeverity {
    LOW,                      // Minor impact
    MEDIUM,                   // Moderate impact
    HIGH,                     // Significant impact
    CRITICAL                  // Severe impact
}

/**
 * Incident status enum
 */
enum class IncidentStatus {
    OPEN,                     // Incident reported
    INVESTIGATING,            // Under investigation
    CONFIRMED,                // Fraud confirmed
    FALSE_POSITIVE,           // Not fraud
    RESOLVED,                 // Resolved
    ESCALATED,                // Escalated to authorities
    CLOSED                    // Closed
}

/**
 * Detection method enum for fraud detection
 */
enum class DetectionMethod {
    AUTOMATED_RULE,           // Rule-based detection
    MACHINE_LEARNING,         // ML model detection
    MANUAL_REVIEW,            // Manual detection
    CUSTOMER_REPORT,          // Customer reported
    BANK_NOTIFICATION,        // Bank/issuer notification
    LAW_ENFORCEMENT,          // Law enforcement
    INTERNAL_AUDIT,           // Internal audit
    THIRD_PARTY               // Third-party notification
}

/**
 * Customer segment type enum
 */
enum class SegmentType {
    RISK_BASED,        // Based on risk scores and fraud indicators
    VALUE_BASED,       // Based on transaction volume and lifetime value
    BEHAVIOR_BASED,    // Based on usage patterns and behavior
    GEOGRAPHIC,        // Based on location
    DEMOGRAPHIC,       // Based on customer demographics
    CUSTOM            // Custom criteria
}
