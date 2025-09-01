package com.luminiadev.basics.common;

import lombok.ToString;

/**
 * Represents the result of the operation along with the boolean status and associated value.
 *
 * @param <T> the type of the result value
 */
@ToString
public class Result<T> {

    private final T result;
    private final boolean value;

    public Result(T result, boolean value) {
        if (result == null) {
            throw new IllegalArgumentException("Result cannot be null");
        }
        this.result = result;
        this.value = value;
    }

    /**
     * Creates a new Result with the specified value and success status.
     *
     * @param result the result value
     * @param value the success status
     * @param <T> the type of the result value
     * @return a new Result instance
     */
    public static <T> Result<T> of(T result, boolean value) {
        return new Result<>(result, value);
    }

    /**
     * Creates a successful Result.
     *
     * @param result the result value
     * @param <T> the type of the result value
     * @return a successful Result instance
     */
    public static <T> Result<T> success(T result) {
        return of(result, true);
    }

    /**
     * Creates a failed Result.
     *
     * @param result the result value
     * @param <T> the type of the result value
     * @return a failed Result instance
     */
    public static <T> Result<T> failure(T result) {
        return of(result, false);
    }

    /**
     * Returns the result value.
     *
     * @return the result value
     */
    public T getResult() {
        return result;
    }

    /**
     * Checks if the operation was successful.
     *
     * @return true if the operation was successful, false otherwise
     */
    public boolean isSuccess() {
        return value;
    }
}