package com.example.cpay.common.dto

/**
 * Projection interface for high risk visitor query results
 */
interface HighRiskVisitorProjection {
    fun getVisitorId(): String
    fun getAnalysisCount(): Long
    fun getAvgRiskScore(): Double
}