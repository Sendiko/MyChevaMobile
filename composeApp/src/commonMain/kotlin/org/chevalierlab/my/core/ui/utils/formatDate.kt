package org.chevalierlab.my.core.ui.utils


import kotlinx.datetime.*
import kotlinx.datetime.format.*

fun formatDateString(inputDate: String): String {
    return try {
        val parsedDate = LocalDate.parse(inputDate)

        val formatter = LocalDate.Format {
            day(padding = Padding.ZERO)
            char(' ')
            monthName(names = MonthNames.ENGLISH_FULL)
        }

        parsedDate.format(formatter)
    } catch (e: Exception) {
        "Invalid date"
    }
}
