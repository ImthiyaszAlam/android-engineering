package com.imthiyas.notesapp.utils


import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatNoteDate(timestamp: Long): String {
    return SimpleDateFormat(
        "MMM dd, yyyy",
        Locale.getDefault()
    ).format(Date(timestamp))
}