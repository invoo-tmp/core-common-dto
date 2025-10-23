package com.example.cpay.common.dto

/**
 * Projection interface for risk level count query results
 */
interface RiskLevelCountProjection {
    fun getRiskLevel(): String
    fun getCount(): Long
}