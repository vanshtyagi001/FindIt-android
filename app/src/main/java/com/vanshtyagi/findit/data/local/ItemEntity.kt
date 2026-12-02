package com.vanshtyagi.findit.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.vanshtyagi.findit.data.remote.ItemDto
import java.util.Date

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey val id: Int,
    val referenceId: String? = null,
    val status: String,
    val itemType: String,
    val color: String? = null,
    val brand: String? = null,
    val location: String,
    val imageFilename: String,
    val imageUrl: String? = null,
    val aiDescription: String? = null,
    val contactInfo: String,
    val timestamp: String? = null,
    val cachedAt: Date = Date()
)

fun ItemEntity.toDto(): ItemDto = ItemDto(
    id = id,
    referenceId = referenceId,
    status = status,
    itemType = itemType,
    color = color,
    brand = brand,
    location = location,
    imageFilename = imageFilename,
    imageUrl = imageUrl,
    aiDescription = aiDescription,
    contactInfo = contactInfo,
    timestamp = timestamp
)

fun ItemDto.toEntity(cachedAt: Date = Date()): ItemEntity = ItemEntity(
    id = id,
    referenceId = referenceId,
    status = status,
    itemType = itemType,
    color = color,
    brand = brand,
    location = location,
    imageFilename = imageFilename,
    imageUrl = imageUrl,
    aiDescription = aiDescription,
    contactInfo = contactInfo,
    timestamp = timestamp,
    cachedAt = cachedAt
)
