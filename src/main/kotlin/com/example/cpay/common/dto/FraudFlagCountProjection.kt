package com.example.cpay.common.dto

/**
 * Projection interface for fraud flag count query results
 */
interface FraudFlagCountProjection {
    fun getFraudFlag(): String
    fun getFlagCount(): Long
}