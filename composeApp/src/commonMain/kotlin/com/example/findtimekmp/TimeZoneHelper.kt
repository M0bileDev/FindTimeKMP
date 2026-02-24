package com.example.findtimekmp

import kotlinx.datetime.TimeZone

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