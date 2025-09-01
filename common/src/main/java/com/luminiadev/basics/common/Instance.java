package com.luminiadev.basics.common;

/**
 * A utility class that allows you to set up an instance once and then work with it.
 *
 * @param <T> instance class type
 */
public final class Instance<T> {

    private T instance;

    /**
     * Gets the instance, if it is set.
     *
     * @return set instance
     * @throws IllegalStateException if the instance is not yet set
     */
    public T get() {
        if (this.instance == null) {
            throw new IllegalStateException("Instance not set yet");
        }
        return this.instance;
    }

    /**
     * Sets the instance.
     *
     * @param instance instance to be set
     * @throws IllegalStateException if the instance is already set
     */
    public void set(T instance) {
        if (this.instance != null) {
            throw new IllegalStateException("Instance already set");
        }
        this.instance = instance;
    }
}
