package com.example.findtimekmp

import kotlinx.datetime.TimeZone

/**
 * A helper interface for working with time zones, formatted times, and dates
 * using the [JetBrains kotlinx-datetime](https://github.com/Kotlin/kotlinx-datetime) library.
 *
 * Provides utilities for querying the current time and date, converting between
 * time zones, and searching for overlapping hours across multiple time zones.
 *
 * ### Gradle Dependency
 * ```toml
 * [versions]
 * kotlinxDateTime = "0.7.1"
 *
 * [libraries]
 * datetime = { module = "org.jetbrains.kotlinx:kotlinx-datetime", version.ref = "kotlinxDateTime" }
 * ```
 */
interface TimeZoneHelper {

    /**
     * Returns a list of all available time zone identifier strings.
     *
     * The list is sourced from [TimeZone.availableZoneIds] provided by the
     * `kotlinx-datetime` library and represents all supported IANA time zone identifiers
     * (e.g. `"America/New_York"`, `"Europe/London"`, `"Asia/Tokyo"`).
     *
     * @return A [List] of time zone identifier strings.
     */
    fun getTimeZoneStrings(): List<String>

    /**
     * Returns the current time formatted as a string, in the device's local time zone.
     *
     * @return A formatted time string representing the current local time (e.g. `"14:35:00"`).
     */
    fun currentTime(): String

    /**
     * Returns the time zone identifier of the device's current local time zone.
     *
     * @return A time zone ID string (e.g. `"America/Chicago"`).
     * @see TimeZone.currentSystemDefault
     */
    fun currentTimeZone(): String

    /**
     * Returns the number of hours difference between the current local time zone
     * and the given time zone.
     *
     * A positive value indicates that [otherTimeZoneId] is ahead of the local time zone,
     * while a negative value indicates it is behind.
     *
     * @param otherTimeZoneId A valid IANA time zone identifier string (e.g. `"Asia/Tokyo"`).
     * @return The hour offset as a [Double] (e.g. `5.5` for UTC+5:30).
     */
    fun hoursFromTimeZone(otherTimeZoneId: String): Double

    /**
     * Returns the current time formatted as a string, converted to the given time zone.
     *
     * @param timezoneId A valid IANA time zone identifier string (e.g. `"Europe/Paris"`).
     * @return A formatted time string representing the current time in the specified time zone
     * (e.g. `"09:15:00"`).
     */
    fun getTime(timezoneId: String): String

    /**
     * Returns the current date formatted as a string, converted to the given time zone.
     *
     * @param timezoneId A valid IANA time zone identifier string (e.g. `"Australia/Sydney"`).
     * @return A formatted date string representing the current date in the specified time zone
     * (e.g. `"2024-06-15"`).
     */
    fun getDate(timezoneId: String): String

    /**
     * Searches for hours of the day that fall within the given range and are valid
     * across all of the provided time zones.
     *
     * This is useful for finding mutually available hours for scheduling across
     * multiple time zones. The search evaluates each hour in the range
     * [[startHour], [endHour]) and checks whether that hour exists within the
     * corresponding local time of every time zone in [timezoneStrings].
     *
     * @param startHour The start of the hour range (inclusive), in 24-hour format (e.g. `9` for 9 AM).
     * @param endHour The end of the hour range (exclusive), in 24-hour format (e.g. `17` for 5 PM).
     * @param timezoneStrings A list of valid IANA time zone identifier strings to check against
     * (e.g. `listOf("America/New_York", "Europe/London", "Asia/Singapore")`).
     * @return A [List] of hours (as [Int]) that satisfy the range condition across all given time zones.
     */
    fun search(startHour: Int, endHour: Int, timezoneStrings: List<String>): List<Int>
}