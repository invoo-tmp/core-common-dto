package com.example.cpay.common.dto.transaction

import com.example.cpay.model.transaction.TransactionStatus
import jakarta.validation.constraints.NotNull

data class UpdateTransactionStatusRequest(
    @field:NotNull(message = "Status is required")
    val status: TransactionStatus,
    
    val reason: String? = null
)