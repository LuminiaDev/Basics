package com.luminiadev.basics.common.time;

import lombok.experimental.UtilityClass;

import java.util.concurrent.TimeUnit;
import java.util.Map;

/**
 * A utility class for formatting time durations into human-readable strings.
 */
@UtilityClass
public class TimeFormatter {

    /**
     * A map of time unit forms for localization.
     */
    private static final Map<String, String[]> DEFAULT_FORMS = Map.of(
            "days", new String[]{"day", "days", "days"},
            "hours", new String[]{"hour", "hours", "hours"},
            "minutes", new String[]{"minute", "minutes", "minutes"},
            "seconds", new String[]{"second", "seconds", "seconds"}
    );

    /**
     * Formats the time in milliseconds using the default localization.
     *
     * @param millis time in milliseconds
     * @return a string representation of the formatted time
     */
    public static String format(long millis) {
        return format(millis, DEFAULT_FORMS);
    }

    /**
     * Formats the time in milliseconds into a localized string representation
     *
     * @param millis time in milliseconds
     * @param language the localization map for custom language support
     * @return a string representation of the formatted time
     */
    public static String format(long millis, Map<String, String[]> language) {
        if (millis < 1000) {
            // Check if there are seconds in the language map
            if (language.containsKey("seconds")) {
                return "0 " + getLocalizedForm(0, language.get("seconds"));
            } else if (language.containsKey("minutes")) {
                return "0 " + getLocalizedForm(0, language.get("minutes"));
            } else if (language.containsKey("hours")) {
                return "0 " + getLocalizedForm(0, language.get("hours"));
            } else if (language.containsKey("days")) {
                return "0 " + getLocalizedForm(0, language.get("days"));
            } else {
                return "";
            }
        }

        long days = TimeUnit.MILLISECONDS.toDays(millis);
        long hours = TimeUnit.MILLISECONDS.toHours(millis) % 24;
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millis) % 60;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) % 60;

        StringBuilder formatted = new StringBuilder();
        appendTimeUnit(formatted, days, language.get("days"));
        appendTimeUnit(formatted, hours, language.get("hours"));
        appendTimeUnit(formatted, minutes, language.get("minutes"));
        appendTimeUnit(formatted, seconds, language.get("seconds"));

        return formatted.toString().trim();
    }

    /**
     * Appends a time unit to the formatted string if the value is greater than 0
     *
     * @param builder the StringBuilder to append to
     * @param value the time unit value
     * @param timeForms the forms of the time unit (e.g., singular, plural)
     */
    private static void appendTimeUnit(StringBuilder builder, long value, String[] timeForms) {
        if (value > 0 && timeForms != null) {
            builder.append(value).append(" ").append(getLocalizedForm(value, timeForms)).append(" ");
        }
    }

    /**
     * Determines the correct form of a noun based on a number.
     *
     * @param number the number to evaluate
     * @param timeForms an array of time forms: singular, plural, and many
     * @return the appropriate form of the noun
     */
    public static String getLocalizedForm(long number, String[] timeForms) {
        long absNumber = Math.abs(number);
        if (absNumber % 100 >= 11 && absNumber % 100 <= 19) {
            return timeForms[2];
        }
        if (absNumber % 10 == 1) {
            return timeForms[0];
        }
        if (absNumber % 10 >= 2 && absNumber % 10 <= 4) {
            return timeForms[1];
        }
        return timeForms[2];
    }
}
