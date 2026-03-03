package com.example.findtimekmp

import io.github.aakira.napier.Napier
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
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
        val currentTimeZone = TimeZone.currentSystemDefault()
        val currentTime = Clock.System.now()

        val otherTimeZone = TimeZone.of(otherTimeZoneId)

        val currentDateTime = currentTime.toLocalDateTime(currentTimeZone)
        val currentOtherDateTime = currentTime.toLocalDateTime(otherTimeZone)

        return abs((currentDateTime.hour - currentOtherDateTime.hour)).toDouble()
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

        val goodHours = mutableListOf<Int>()
        val timeRange = IntRange(max(0, startHour), min(23, endHour))
        val currentTimeZone = TimeZone.currentSystemDefault()

        for (hour in timeRange) {
            var isGoodHour = false

            for (zone in timezoneStrings) {
                val otherTimeZone = TimeZone.of(zone)
                if (otherTimeZone == currentTimeZone) continue

                val isValid = isValid(
                    timeRange = timeRange,
                    hour = hour,
                    currentTimeZone = currentTimeZone,
                    otherTimeZone = otherTimeZone
                )
                if (!isValid) {
                    Napier.d("Hour: $hour is not valid for time range and this time zone: $otherTimeZone")
                    isGoodHour = false
                    break
                } else {
                    Napier.d("Hour: $hour is valid for time range and this time zone: $otherTimeZone")
                    isGoodHour = true
                }
            }

            if (isGoodHour) goodHours.add(hour)
        }

        return goodHours
    }

    /**
     * currentTimeZone = New York (EST, UTC-5)
     * otherTimeZone = Tokyo (JST, UTC+9)
     * Current UTC time = 2024-01-15 22:00 UTC
     * hour = 9
     * timeRange = 8..17
     *
     * First block — getting the current date in Tokyo:
     * Step 1: Get the current moment in time → 2024-01-15 22:00 UTC
     * Step 2: Convert to Tokyo time → 2024-01-16 07:00 — date is now the 16th
     * Step 3: Build new datetime keeping Tokyo's date but replacing time with our hour → 2024-01-16 09:00
     *
     * Second block — the conversion:
     * Step 1: Take 2024-01-16 09:00 and say "this is 9am in New York" → anchoring to New York gives us 2024-01-16 14:00 UTC
     * Step 2: Ask "what time is that instant in Tokyo?" → 2024-01-17 23:00 — date flipped to the 17th!
     * Step 3: Is 23 (11pm) in 8..17? No ❌
     *
     */
    private fun isValid(
        timeRange: IntRange,
        hour: Int,
        currentTimeZone: TimeZone,
        otherTimeZone: TimeZone
    ): Boolean {
        if (hour !in timeRange) {
            return false
        }

        //region block1

        //1
        val currentTime = Clock.System.now()

        //2
        val currentOtherDateTime = currentTime.toLocalDateTime(otherTimeZone)

        //3
        val otherDateTimeWithHour = with(currentOtherDateTime) {
            LocalDateTime(
                year,
                month.ordinal,
                day,
                hour,
                0, 0, 0
            )
        }
        //endregion

        //region block2
        //1
        val localInstant = otherDateTimeWithHour.toInstant(currentTimeZone)

        //2
        val convertedTime = localInstant.toLocalDateTime(otherTimeZone)
        Napier.d("Hour $hour in time range ${otherTimeZone.id} is ${convertedTime.hour}")

        //3
        //When it's hour:00 in my timezone, what hour is it in the
        //other timezone, and is that hour within the allowed range
        return convertedTime.hour in timeRange

        //endregion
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

    companion object {

        fun isSelected(selectedStates: Map<Int, Boolean>, index: Int): Boolean {
            return (selectedStates.containsKey(index) && (true == selectedStates[index]))
        }

        /**
         * returns a list of selected time zones based on the selected state map
         */
        fun getSelectedTimeZones(
            timezoneStrings: List<String>,
            selectedStates: Map<Int, Boolean>
        ): List<String> {
            val selectedTimezones = mutableListOf<String>()
            selectedStates.keys.forEach {
                val timezone = timezoneStrings[it]
                if (isSelected(selectedStates, it) && !selectedTimezones.contains(timezone)) {
                    selectedTimezones.add(timezone)
                }
            }
            return selectedTimezones
        }
    }
}