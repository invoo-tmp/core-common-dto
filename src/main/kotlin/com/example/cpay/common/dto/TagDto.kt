package com.example.cpay.common.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

data class TagDto(
    val id: Long,
    val name: String,
    val color: String?,
    val description: String?,
    val usageCount: Int,
    val createdAt: LocalDateTime,
    val createdBy: String?
)

data class TagCreateDto(
    @field:NotBlank(message = "Tag name is required")
    @field:Size(min = 1, max = 50, message = "Tag name must be between 1 and 50 characters")
    @field:Pattern(regexp = "^[a-zA-Z0-9\\s\\-_]+$", message = "Tag name can only contain letters, numbers, spaces, hyphens and underscores")
    val name: String,
    
    @field:Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "Color must be a valid hex color code (e.g., #FF5733)")
    val color: String? = null,
    
    @field:Size(max = 500, message = "Description must not exceed 500 characters")
    val description: String? = null
)

data class TagUpdateDto(
    @field:Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "Color must be a valid hex color code (e.g., #FF5733)")
    val color: String? = null,
    
    @field:Size(max = 500, message = "Description must not exceed 500 characters")
    val description: String? = null
)

data class TagSuggestionDto(
    val id: Long,
    val name: String,
    val color: String?,
    val usageCount: Int
)

data class CustomerTagsDto(
    val customerId: String,
    val tags: List<TagDto>
)

data class CustomerTagsUpdateDto(
    val tagIds: List<Long>
)

data class BulkTagOperationDto(
    val customerIds: List<String>,
    val tagIds: List<Long>,
    val operation: TagOperation
)

enum class TagOperation {
    ADD,
    REMOVE,
    REPLACE
}

data class TagStatisticsDto(
    val totalTags: Long,
    val totalTaggedCustomers: Long,
    val topTags: List<TagUsageDto>
)

data class TagUsageDto(
    val tag: TagDto,
    val customerCount: Long,
    val percentage: Double
)