package com.yurii.pavlenko.format;

/**
 * Prepares output strings for factory results.
 */
public class ResultFormatter {

    private static final String SIZE_MESSAGE = "%d";

    /**
     * Formats the BoxSize for console.
     */
    public String formatBoxSize(int size) {
        return String.format("Box size: " + SIZE_MESSAGE, size);
    }
}