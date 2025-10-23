package com.example.cpay.common.dto

/**
 * Projection interface for fraud statistics query results
 */
interface FraudStatsProjection {
    fun getTotalAnalyses(): Long
    fun getBotCount(): Long
    fun getBlockedCount(): Long
    fun getReviewCount(): Long
    fun getAvgRiskScore(): Double
}