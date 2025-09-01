package com.luminiadev.basics.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A utility class for paginating a list of items into smaller pages.
 *
 * @param <T> the type of elements in the list
 */
public class Paginator<T> {

    private final int itemsPerPage;

    public Paginator(int itemsPerPage) {
        if (itemsPerPage <= 0) {
            throw new IllegalArgumentException("Items per page must be greater than 0");
        }
        this.itemsPerPage = itemsPerPage;
    }

    /**
     * Retrieves a specific page of items from the list.
     *
     * @param page the page index (0-based)
     * @param items the list of items to paginate
     * @return a list of items on the specified page
     * @throws IndexOutOfBoundsException If the page index is out of range
     */
    public List<T> getPage(int page, List<T> items) {
        if (page < 0) {
            throw new IndexOutOfBoundsException("Page index cannot be negative");
        }

        int totalItems = items.size();
        int totalPages = (int) Math.ceil((double) totalItems / itemsPerPage);

        if (page >= totalPages) {
            throw new IndexOutOfBoundsException("Page index exceeds total pages");
        }

        int startIndex = page * itemsPerPage;
        int endIndex = Math.min(startIndex + itemsPerPage, totalItems);

        return new ArrayList<>(items.subList(startIndex, endIndex));
    }

    /**
     * Divides the list into pages and returns all pages as a map.
     *
     * @param items the list of items to paginate
     * @return a map where the key is the page index (0-based) and the value is the list of items on that page
     */
    public Map<Integer, List<T>> getPages(List<T> items) {
        Map<Integer, List<T>> pages = new HashMap<>();
        int totalItems = items.size();
        int totalPages = (int) Math.ceil((double) totalItems / itemsPerPage);

        for (int i = 0; i < totalPages; i++) {
            int startIndex = i * itemsPerPage;
            int endIndex = Math.min(startIndex + itemsPerPage, totalItems);
            pages.put(i, new ArrayList<>(items.subList(startIndex, endIndex)));
        }

        return pages;
    }

    /**
     * Returns the total number of pages for the given list.
     *
     * @param items the list of items to paginate
     * @return the total number of pages
     */
    public int getTotalPages(List<T> items) {
        return (int) Math.ceil((double) items.size() / itemsPerPage);
    }

    /**
     * Checks if a given page index is valid for the list.
     *
     * @param page the page index (0-based)
     * @param items the list of items to paginate
     * @return true if the page index is valid; false otherwise
     */
    public boolean isValidPage(int page, List<T> items) {
        return page >= 0 && page < this.getTotalPages(items);
    }
}
