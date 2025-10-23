package com.example.cpay.common.dto

import com.example.cpay.model.transaction.TransactionStatus
import java.math.BigDecimal
import java.time.LocalDateTime

// WebSocket message types for cashier
enum class CashierMessageType {
    TRANSACTION_UPDATE,
    BALANCE_UPDATE,
    SESSION_STATUS,
    THREE_DS_REQUIRED,
    NOTIFICATION
}

// Main WebSocket message wrapper
data class CashierWebSocketMessage(
    val type: CashierMessageType,
    val payload: Any,
    val timestamp: LocalDateTime = LocalDateTime.now()
)

// Transaction update with 3DS info
data class CashierTransactionUpdate(
    val transactionId: String,
    val status: TransactionStatus,
    val amount: BigDecimal,
    val currency: String,
    val message: String? = null,
    val threeDSData: ThreeDSInfo? = null,
    val redirectUrl: String? = null,
    val errorCode: String? = null,
    val providerMessage: String? = null
)

// 3DS information for redirects
data class ThreeDSInfo(
    val redirectUrl: String,
    val redirectMethod: String = "POST",
    val redirectParams: Map<String, String> = emptyMap(),
    val returnUrl: String? = null,
    val displayMode: ThreeDSDisplayMode = ThreeDSDisplayMode.IFRAME
)

enum class ThreeDSDisplayMode {
    IFRAME,      // Display in iframe within cashier
    POPUP,       // Open in new window/tab
    REDIRECT     // Full page redirect
}

// Balance update notification
data class CashierBalanceUpdate(
    val balance: BigDecimal,
    val currency: String,
    val wageredAmount: BigDecimal? = null,
    val reason: String? = null
)

// Session status update
data class CashierSessionStatus(
    val sessionId: String,
    val status: SessionStatusType,
    val message: String? = null,
    val expiresIn: Long? = null // seconds until expiry
)

enum class SessionStatusType {
    CONNECTED,
    RECONNECTED,
    EXPIRING_SOON,
    EXPIRED,
    ERROR
}

// General notification
data class CashierNotification(
    val level: NotificationLevel,
    val title: String,
    val message: String,
    val actionUrl: String? = null,
    val actionLabel: String? = null,
    val autoClose: Boolean = true,
    val duration: Int = 5000 // milliseconds
)

enum class NotificationLevel {
    INFO,
    SUCCESS,
    WARNING,
    ERROR
}

// WebSocket connection request
data class CashierConnectRequest(
    val sessionId: String,
    val reconnect: Boolean = false
)

// WebSocket acknowledgment
data class CashierAcknowledgment(
    val messageId: String,
    val status: AckStatus,
    val timestamp: LocalDateTime = LocalDateTime.now()
)

enum class AckStatus {
    RECEIVED,
    PROCESSED,
    ERROR
}