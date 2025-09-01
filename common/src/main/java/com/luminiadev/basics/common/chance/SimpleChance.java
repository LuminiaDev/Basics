package com.luminiadev.basics.common.chance;

import lombok.Data;

/**
 * This class represents the simplest implementation of chance.
 *
 * @param <T> stored value
 */
@Data
public final class SimpleChance<T> implements Chance {
    private final double chance;
    private final T value;

    @Override
    public double getChance() {
        return chance;
    }
}
