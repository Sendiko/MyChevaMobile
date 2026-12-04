package org.chevalierlab.my.core.ui.utils

import kotlinx.datetime.DayOfWeek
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

fun formatFullIndonesianDate(inputDate: String): String {
    return try {
        val parsedDate = LocalDate.parse(inputDate.take(10))
        val dayName = when (parsedDate.dayOfWeek) {
            DayOfWeek.MONDAY -> "Senin"
            DayOfWeek.TUESDAY -> "Selasa"
            DayOfWeek.WEDNESDAY -> "Rabu"
            DayOfWeek.THURSDAY -> "Kamis"
            DayOfWeek.FRIDAY -> "Jumat"
            DayOfWeek.SATURDAY -> "Sabtu"
            DayOfWeek.SUNDAY -> "Minggu"
        }
        val monthFull = when (parsedDate.month) {
            Month.JANUARY -> "Januari"
            Month.FEBRUARY -> "Februari"
            Month.MARCH -> "Maret"
            Month.APRIL -> "April"
            Month.MAY -> "Mei"
            Month.JUNE -> "Juni"
            Month.JULY -> "Juli"
            Month.AUGUST -> "Agustus"
            Month.SEPTEMBER -> "September"
            Month.OCTOBER -> "Oktober"
            Month.NOVEMBER -> "November"
            Month.DECEMBER -> "Desember"
        }
        "$dayName, ${parsedDate.day} $monthFull ${parsedDate.year}"
    } catch (e: Exception) {
        inputDate.ifBlank { "-" }
    }
}

fun formatShortIndonesianWeekdayAndDay(inputDate: String): Pair<String, String> {
    return try {
        val parsedDate = LocalDate.parse(inputDate.take(10))
        val dayShort = when (parsedDate.dayOfWeek) {
            DayOfWeek.MONDAY -> "Sen"
            DayOfWeek.TUESDAY -> "Sel"
            DayOfWeek.WEDNESDAY -> "Rab"
            DayOfWeek.THURSDAY -> "Kam"
            DayOfWeek.FRIDAY -> "Jum"
            DayOfWeek.SATURDAY -> "Sab"
            DayOfWeek.SUNDAY -> "Min"
        }
        dayShort to parsedDate.day.toString()
    } catch (_: Exception) {
        "" to inputDate.take(2)
    }
}
