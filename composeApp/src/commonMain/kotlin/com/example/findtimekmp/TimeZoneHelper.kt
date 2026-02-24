package com.example.findtimekmp

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

/**
 * A helper interface for working with time zones, formatted times, and dates
 * using the [JetBrains kotlinx-datetime](https://github.com/Kotlin/kotlinx-datetime) library.
 */
interface TimeZoneHelper {

    /**
     * Returns a list of all available time zone identifier strings.
     */
    fun getTimeZoneStrings(): List<String>

    /**
     * Returns the current time formatted as a string, in the device's local time zone.
     */
    fun currentTime(): String

    /**
     * Returns the time zone identifier of the device's current local time zone.
     */
    fun currentTimeZone(): String

    /**
     * Returns the number of hours difference between the current local time zone
     * and the given time zone.
     */
    fun hoursFromTimeZone(otherTimeZoneId: String): Double

    /**
     * Returns the current time formatted as a string, converted to the given time zone.
     */
    fun getTime(timezoneId: String): String

    /**
     * Returns the current date formatted as a string, converted to the given time zone.
     */
    fun getDate(timezoneId: String): String

    /**
     * Searches for hours of the day that fall within the given range and are valid
     * across all of the provided time zones.
     */
    fun search(startHour: Int, endHour: Int, timezoneStrings: List<String>): List<Int>
}

class TimeZoneHelperImpl : TimeZoneHelper {
    override fun getTimeZoneStrings(): List<String> = TimeZone.availableZoneIds.sorted()

    override fun currentTime(): String {
        val currentTime = Clock.System.now()
        val localDateTime = currentTime.toLocalDateTime(TimeZone.currentSystemDefault())

        return formatDateTime(localDateTime)
    }

    override fun currentTimeZone(): String {
        val currentTimeZone = TimeZone.currentSystemDefault()

        return currentTimeZone.toString()
    }

    override fun hoursFromTimeZone(otherTimeZoneId: String): Double {
        TODO("Not yet implemented")
    }

    override fun getTime(timezoneId: String): String {
        val localDateTime = currentDateTimeWithZoneId(timezoneId)

        return formatDateTime(localDateTime)
    }

    override fun getDate(timezoneId: String): String {
        val localDateTime = currentDateTimeWithZoneId(timezoneId)

        return "${localDateTime.dayOfWeek.name.replaceFirstChar { it.uppercase() }}, " +
                "${localDateTime.month.name.replaceFirstChar { it.uppercase() }} " +
                "${localDateTime.date.day}"
    }

    override fun search(
        startHour: Int,
        endHour: Int,
        timezoneStrings: List<String>
    ): List<Int> {
        TODO("Not yet implemented")
    }

    /**
     * Creates and converts current time into local date time with time zone.
     */
    private fun currentDateTimeWithZoneId(timezoneId: String): LocalDateTime {
        val timeZone = TimeZone.of(timezoneId)
        val currentTime = Clock.System.now()
        val localDateTime = currentTime.toLocalDateTime(timeZone)
        return localDateTime
    }

    /**
     * Converts a LocalDateTime to a 12-hour formatted time string (e.g. 9:05am).
     */
    fun formatDateTime(dateTime: LocalDateTime): String {

        val stringBuilder = StringBuilder()

        val minute = dateTime.minute
        var hour = dateTime.hour % 12
        if (hour == 0) hour = 12

        val amPm = if (dateTime.hour < 12) "am" else "pm"

        stringBuilder.append(hour.toString())
        stringBuilder.append(":")

        if (minute < 10) stringBuilder.append("0")
        stringBuilder.append(minute.toString())

        stringBuilder.append(amPm)

        return stringBuilder.toString()
    }

}