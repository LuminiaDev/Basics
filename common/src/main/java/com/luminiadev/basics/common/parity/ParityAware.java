package com.luminiadev.basics.common.parity;

/**
 * An interface for comparing an object to another and returning their parity.
 *
 * @param <T> the type of objects being compared
 */
public interface ParityAware<T> {

    /**
     * Returns the parity between the current object and the specified object.
     *
     * @param other the object to compare to
     * @return the {@link Parity} representing the comparison result
     */
    Parity getParity(T other);
}
