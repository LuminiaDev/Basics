package com.luminiadev.basics.common.parity;

/**
 * Represents the comparison result between two comparable values.
 */
public enum Parity {
    LOWER,
    EQUAL,
    HIGHER;

    /**
     * Gets the ordinal position of the current parity.
     *
     * @return the ordinal position of this enum constant
     */
    public int getPosition() {
        return this.ordinal();
    }

    /**
     * Checks if the current parity is LOWER.
     *
     * @return true if the parity is LOWER, false otherwise
     */
    public boolean isLower() {
        return this == LOWER;
    }

    /**
     * Checks if the current parity is LOWER or EQUAL.
     *
     * @return true if the parity is LOWER or EQUAL, false otherwise
     */
    public boolean isLowerOrEqual() {
        return this != HIGHER;
    }

    /**
     * Checks if the current parity is EQUAL.
     *
     * @return true if the parity is EQUAL, false otherwise
     */
    public boolean isEqual() {
        return this == EQUAL;
    }

    /**
     * Checks if the current parity is HIGHER or EQUAL.
     *
     * @return true if the parity is HIGHER or EQUAL, false otherwise
     */
    public boolean isHigherOrEqual() {
        return this != LOWER;
    }

    /**
     * Checks if the current parity is HIGHER.
     *
     * @return true if the parity is HIGHER, false otherwise
     */
    public boolean isHigher() {
        return this == HIGHER;
    }

    /**
     * Compares two comparable values and determines their parity.
     *
     * @param original the first value to compare
     * @param other    the second value to compare
     * @param <T>      the type of values being compared
     * @return the parity result of the comparison
     */
    public static <T extends Comparable<T>> Parity compare(T original, T other) {
        int result = original.compareTo(other);
        if (result < 0) {
            return LOWER;
        } else if (result > 0) {
            return HIGHER;
        } else {
            return EQUAL;
        }
    }
}
