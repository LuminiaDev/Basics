package com.luminiadev.basics.common.time;

import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A utility for parsing time from string to milliseconds.
 */
@UtilityClass
public class TimeParser {

    private static final Pattern TIME_PATTERN = Pattern.compile("(\\d+)(mo|[smhdwy])?");

    /**
     * Parses the passed time represented as a string in milliseconds with the default time unit.
     *
     * @param timeString the time string
     * @return time in milliseconds
     */
    public static Long parse(String timeString) {
        return parse(timeString, TimeUnit.SECONDS);
    }

    /**
     * Parses the passed time represented as a string in milliseconds.
     *
     * @param timeString the time string
     * @param defaultTimeUnit time unit by default. If no unit is found in the string when parsing it, the default unit will be used
     * @return time in milliseconds
     */
    public static @Nullable Long parse(String timeString, TimeUnit defaultTimeUnit) {
        Matcher matcher = TIME_PATTERN.matcher(timeString.trim().toLowerCase());

        if (!matcher.find()) {
            return null;
        }

        long number = Long.parseLong(matcher.group(1));
        String unit = matcher.group(2);

        if (unit == null) {
            return defaultTimeUnit.toMillis(number);
        }

        return switch(unit) {
            case "s" -> TimeUnit.SECONDS.toMillis(number);
            case "m" -> TimeUnit.MINUTES.toMillis(number);
            case "h" -> TimeUnit.HOURS.toMillis(number);
            case "d" -> TimeUnit.DAYS.toMillis(number);
            case "w" -> TimeUnit.DAYS.toMillis(7 * number);
            case "mo" -> TimeUnit.DAYS.toMillis(30 * number);
            case "y" -> TimeUnit.DAYS.toMillis(365 * number);
            default -> defaultTimeUnit.toMillis(number);
        };
    }

    /**
     * Checks if the passed time represented as a string can be parsed.
     *
     * @param timeString the time string
     * @return true if it can be parsed, otherwise false
     */
    public static boolean canParse(String timeString) {
        return TIME_PATTERN.matcher(timeString.trim().toLowerCase()).matches();
    }
}
