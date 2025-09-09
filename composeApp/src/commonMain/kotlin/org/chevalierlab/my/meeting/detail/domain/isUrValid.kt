package org.chevalierlab.my.meeting.detail.domain

import io.ktor.http.Url // Import from Ktor instead of java.net

/**
 * Validates if a string represents a well-formed URL structure for multiplatform use.
 *
 * It uses Ktor's Url parser, which works across JVM, JS, and Native platforms.
 * The logic mimics the original check by ensuring a host component exists after parsing.
 *
 * @param url The string to validate.
 * @return True if the string parses successfully and contains a host, false otherwise.
 */
fun isValidUrl(url: String): Boolean {
    return try {
        // Attempt to parse the string into a Ktor Url object.
        val parsedUrl = Url(url)

        // Replicate the original logic: check that a host is present.
        // Relative URLs like "/path/to/resource" will parse successfully
        // but have an empty host, so this check ensures we're looking for an absolute-like URL.
        parsedUrl.host.isNotEmpty()
    } catch (e: Exception) {
        // Catch exceptions thrown by Ktor's parser for malformed URLs
        // (e.g., invalid characters, scheme issues).
        false
    }
}