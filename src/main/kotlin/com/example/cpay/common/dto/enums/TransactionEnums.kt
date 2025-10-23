package com.example.cpay.common.dto.enums

/**
 * Enum representing the status of a transaction.
 */
enum class TransactionStatus {
    // Payment statuses
    PENDING,                       // Transaction has been initiated but not yet processed
    AWAITING_PROVIDER_SELECTION,   // Payment initiated, waiting for user to select a payment provider
    PROVIDER_SELECTED,             // User has selected a payment provider, but not yet redirected
    USER_REDIRECTED_TO_PROVIDER,   // User has been redirected to the payment provider's page
    PROCESSING,                    // Transaction is currently being processed by the payment provider
    AWAITING_USER_ACTION,          // Waiting for user to complete action on provider's side
    AWAITING_3DS,                  // Waiting for 3D Secure authentication
    PROVIDER_CALLBACK_RECEIVED,    // Received callback from provider, but not yet finalized
    SECURE3DS_COMPLETED,           // 3DS authentication completed successfully
    SECURE3DS_FAILED,              // 3DS authentication failed
    COMPLETED,                     // Transaction has been successfully completed
    FAILED,                        // Transaction has failed during processing
    DECLINED,                      // Transaction was declined by the payment provider or issuing bank
    REFUNDED,                      // Transaction was refunded (partially or fully)
    VOIDED,                        // Transaction was voided (canceled before settlement)
    EXPIRED,                       // Transaction has expired (e.g., payment link expired)
    ABANDONED,                     // User abandoned the payment process
    AWAITING_MANUAL_PROCESSING,    // Transaction requires manual intervention

    // Withdrawal specific statuses
    WITHDRAWAL_INITIATED,              // Withdrawal process has been started
    AWAITING_PAYOUT_PROVIDER_SELECTION,// Waiting for user to select a payout provider
    AWAITING_PAYOUT_DETAILS,           // Waiting for user to provide withdrawal details (e.g., card info)
    AWAITING_PAYOUT_CONFIRMATION,      // Waiting for user to confirm withdrawal details
    PAYOUT_PROCESSING,                 // Withdrawal is being processed by provider
    PAYOUT_COMPLETED,                  // Withdrawal has been successfully completed
    PAYOUT_FAILED,                     // Withdrawal has failed during processing
    PAYOUT_DECLINED,                   // Withdrawal was declined by provider or receiving institution
    PAYOUT_CANCELLED,                  // Withdrawal was cancelled by merchant or user

    // P2P Transfer statuses
    USER_MADE_TRANSFER,                // User has confirmed they completed the P2P transfer
    PROVIDER_CONFIRMED,                // Provider has confirmed receiving the P2P transfer

    // Additional statuses for cashier module
    REQUESTED,                         // Transaction requested but not yet approved
    PENDING_APPROVAL,                  // Transaction awaiting approval
    REJECTED                          // Transaction rejected
}

/**
 * Enum representing the type of transaction.
 */
enum class TransactionType {
    // Payment types
    PAYMENT,       // Standard payment transaction
    REFUND,        // Refund transaction
    AUTHORIZATION, // Authorization without capture
    CAPTURE,       // Capture of a previous authorization
    VOID,          // Void/cancellation of a transaction
    DEPOSIT,       // Deposit transaction (alias for PAYMENT in cashier context)
    CHARGEBACK,    // Chargeback transaction

    // Withdrawal types
    WITHDRAWAL,    // Standard withdrawal/payout transaction
    WITHDRAWAL_REVERSAL // Reversal of a withdrawal transaction
}

/**
 * Enum representing the processing type of a transaction.
 */
enum class TransactionProcessingType {
    AUTO,    // Transaction is processed automatically
    MANUAL   // Transaction requires manual processing
}
