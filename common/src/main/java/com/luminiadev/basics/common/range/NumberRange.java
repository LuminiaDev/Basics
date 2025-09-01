package com.luminiadev.basics.common.range;

/**
 * Represents an inclusive range of comparable values.
 *
 * @param from the starting value of the range (inclusive)
 * @param to   the ending value of the range (inclusive)
 * @param <T>  the type of the value, must be Comparable
 */
public record NumberRange<T extends Number & Comparable<T>>(T from, T to) {

    /**
     * Constructs a NumberRange and validates that from <= to.
     *
     * @throws IllegalArgumentException if from is greater than to
     */
    public NumberRange {
        if (from.compareTo(to) > 0) {
            throw new IllegalArgumentException("From value cannot be greater than to value");
        }
    }

    /**
     * Checks if a value falls within this range.
     *
     * @param value the value to check
     * @return true if the value is between from and to (inclusive), false otherwise
     */
    public boolean inRange(T value) {
        return value.compareTo(from) >= 0 && value.compareTo(to) <= 0;
    }
}
