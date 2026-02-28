package com.example.findtimekmp.ui

import androidx.compose.runtime.Composable

typealias onAddType = (List<String>) -> Unit
typealias onDismissType = () -> Unit
typealias composeFun = @Composable () -> Unit
typealias topBarFun = @Composable (Int) -> Unit

@Composable
fun EmptyComposable() {
}

/**
 * Searches for a timezone string within the provided list, prioritizing
 * prefix matches over substring matches.
 *
 * @param searchString The query string to search for.
 * @return Index of the first match, or -1 if no match is found.
 */
fun List<String>.searchZones(searchString: String): Int {
    var timezone = firstOrNull { it.startsWith(searchString, ignoreCase = true) }
    if (timezone == null) {
        timezone = firstOrNull { it.contains(searchString, ignoreCase = true) }
    }
    if (timezone != null) {
        return indexOf(timezone)
    }
    return -1
}

/**
 * Extracts selected timezone strings from the list based on a selection state map.
 *
 * @param selectedStates Map of list index to selection state (true = selected).
 * @return List of timezone strings corresponding to selected entries.
 */
fun List<String>.getTimezones(selectedStates: Map<Int, Boolean>): List<String> {
    val timezoneIndexes = selectedStates.map { if (it.value) it.key else -1 }
    return buildList {
        timezoneIndexes.forEach { index ->
            if (index != -1) {
                add(this@getTimezones[index])
            }
        }
    }
}