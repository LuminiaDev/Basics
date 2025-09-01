package com.luminiadev.basics.common.chance;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Represents an object that has a chance (weight) to be selected.
 * Provides a utility method for selecting an item from a list based on its chance.
 */
public interface Chance {

    /**
     * Returns the chance (weight) of this object.
     *
     * @return the chance value
     */
    double getChance();

    /**
     * Selects an item from a list based on its chance.
     *
     * @param <T> the type of the items in the list (must implement Chance)
     * @param entries the list of items to select from
     * @return the selected item, or null if the list is empty or total chance is 0
     */
    static <T extends Chance> T from(List<T> entries) {
        if (entries.isEmpty()) {
            return null;
        }

        double totalWeight = 0.0;
        for (T entry : entries) {
            totalWeight += entry.getChance();
        }

        if (totalWeight <= 0) {
            return null;
        }

        double randomValue = ThreadLocalRandom.current().nextDouble(totalWeight);
        double cumulativeWeight = 0.0;

        // Select an entry based on the random value
        for (T entry : entries) {
            cumulativeWeight += entry.getChance();
            if (randomValue <= cumulativeWeight) {
                return entry;
            }
        }

        // Fallback: return the last entry (should not happen if weights are correct)
        return entries.get(entries.size() - 1);
    }
}
