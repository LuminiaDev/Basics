package com.luminiadev.basics.common.range.simple;

/**
 * Represents an inclusive range of double values.
 *
 * @param from the starting value of the range (inclusive)
 * @param to   the ending value of the range (inclusive)
 */
public record DoubleRange(double from, double to) {

    /**
     * Checks if a number falls within this range.
     *
     * @param number the number to check
     * @return true if the number is between from and to (inclusive), false otherwise
     * @throws IllegalArgumentException if from is greater than to
     */
    public boolean inRange(double number) {
        if (from > to) {
            throw new IllegalArgumentException("From value cannot be greater than to value");
        }
        return number >= from && number <= to;
    }
}
