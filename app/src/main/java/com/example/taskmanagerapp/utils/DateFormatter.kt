package com.example.taskmanagerapp.utils

import java.text.SimpleDateFormat
import java.util.*

object DateFormatter {

    private const val DISPLAY_FORMAT = "MMM dd, yyyy" // Example: Aug 08, 2025

    fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat(DISPLAY_FORMAT, Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    fun parseDate(year: Int, month: Int, day: Int): Long {
        val calendar = Calendar.getInstance()
        calendar.set(year, month, day, 0, 0, 0) // midnight
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

}