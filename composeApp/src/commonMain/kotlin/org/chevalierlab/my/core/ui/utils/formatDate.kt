package org.chevalierlab.my.core.ui.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char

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

fun formatShortIndonesianDate(inputDate: String): String {
    return try {
        val parsedDate = LocalDate.parse(inputDate.take(10))
        val monthShort = when (parsedDate.month) {
            Month.JANUARY -> "Jan"
            Month.FEBRUARY -> "Feb"
            Month.MARCH -> "Mar"
            Month.APRIL -> "Apr"
            Month.MAY -> "Mei"
            Month.JUNE -> "Jun"
            Month.JULY -> "Jul"
            Month.AUGUST -> "Agu"
            Month.SEPTEMBER -> "Sep"
            Month.OCTOBER -> "Okt"
            Month.NOVEMBER -> "Nov"
            Month.DECEMBER -> "Des"
        }
        "${parsedDate.day} $monthShort"
    } catch (e: Exception) {
        inputDate
    }
}
