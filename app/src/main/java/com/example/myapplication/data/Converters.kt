package com.example.myapplication.data

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromLongToDate(value: Long?): java.util.Date? =
        value?.let { java.util.Date(it) }

    @TypeConverter
    fun fromDateToLong(date: java.util.Date?): Long? =
        date?.time
}