package com.example.cpay.common.dto.enums

/**
 * Enum representing different types of payment providers
 */
enum class PaymentProviderType {
    /**
     * Credit/Debit card providers (VISA, MasterCard, MIR, etc.)
     */
    CARD,

    /**
     * Peer-to-peer transfer providers (bank transfers with beneficiary details)
     */
    P2P,

    /**
     * Cryptocurrency payment providers
     */
    CRYPTO,

    /**
     * Alternative payment methods (e-wallets, etc.)
     */
    APM
}
