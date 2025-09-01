package com.luminiadev.basics.common.parity;

/**
 * Represents a set of rules for comparing two comparable values based on their parity.
 */
public enum ParityRule {
    /**
     * Represents the rule where the first value is strictly lower than the second value.
     */
    LOWER {
        @Override
        public <T extends Comparable<T>> boolean matches(T original, T other) {
            return Parity.compare(original, other).isLower();
        }
    },

    /**
     * Represents the rule where the first value is lower than or equal to the second value.
     */
    LOWER_OR_EQUAL {
        @Override
        public <T extends Comparable<T>> boolean matches(T original, T other) {
            return Parity.compare(original, other).isLowerOrEqual();
        }
    },

    /**
     * Represents the rule where the first value is equal to the second value.
     */
    EQUAL {
        @Override
        public <T extends Comparable<T>> boolean matches(T original, T other) {
            return Parity.compare(original, other).isEqual();
        }
    },

    /**
     * Represents the rule where the first value is higher than or equal to the second value.
     */
    HIGHER_OR_EQUAL {
        @Override
        public <T extends Comparable<T>> boolean matches(T original, T other) {
            return Parity.compare(original, other).isHigherOrEqual();
        }
    },

    /**
     * Represents the rule where the first value is strictly higher than the second value.
     */
    HIGHER {
        @Override
        public <T extends Comparable<T>> boolean matches(T original, T other) {
            return Parity.compare(original, other).isHigher();
        }
    };

    /**
     * Checks if the parity rule matches the comparison result of two values.
     *
     * @param original the first value to compare
     * @param other the second value to compare
     * @param <T> the type of values being compared, which must implement Comparable
     * @return true if the rule matches the comparison result, false otherwise
     */
    public abstract <T extends Comparable<T>> boolean matches(T original, T other);
}
