package com.vanshtyagi.findit.data.local

import androidx.room.TypeConverter
import java.util.Date

class RoomConverters {

    @TypeConverter
    fun fromDate(date: Date?): Long? = date?.time

    @TypeConverter
    fun toDate(millis: Long?): Date? = millis?.let { Date(it) }

    @TypeConverter
    fun fromStringList(list: List<String>?): String? = list?.joinToString(separator = "||")

    @TypeConverter
    fun toStringList(raw: String?): List<String>? =
        raw?.takeIf { it.isNotEmpty() }?.split("||")
}
