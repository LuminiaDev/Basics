package com.luminiadev.basics.common;

import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

/**
 * Utility class for parsing numbers from strings.
 */
@UtilityClass
public class NumberParser {

    /**
     * Parses a string into an integer.
     *
     * @param string the string to parse
     * @return the parsed integer, or null if parsing fails
     */
    public static @Nullable Integer parseInt(String string) {
        return parseNumber(string, Integer::parseInt);
    }

    /**
     * Parses a string into a long.
     *
     * @param string the string to parse
     * @return the parsed long, or null if parsing fails
     */
    public static @Nullable Long parseLong(String string) {
        return parseNumber(string, Long::parseLong);
    }

    /**
     * Parses a string into a double.
     *
     * @param string the string to parse
     * @return the parsed double, or null if parsing fails
     */
    public static @Nullable Double parseDouble(String string) {
        return parseNumber(string, Double::parseDouble);
    }

    /**
     * Parses a string into a float.
     *
     * @param string the string to parse
     * @return the parsed float, or null if parsing fails
     */
    public static @Nullable Float parseFloat(String string) {
        return parseNumber(string, Float::parseFloat);
    }

    /**
     * Parses a string into a short.
     *
     * @param string the string to parse
     * @return the parsed short, or null if parsing fails
     */
    public static @Nullable Short parseShort(String string) {
        return parseNumber(string, Short::parseShort);
    }

    /**
     * Parses a string into a byte.
     *
     * @param string the string to parse
     * @return the parsed byte, or null if parsing fails
     */
    public static @Nullable Byte parseByte(String string) {
        return parseNumber(string, Byte::parseByte);
    }

    /**
     * Generic method to parse a string into a number using a provided parser function.
     *
     * @param string the string to parse
     * @param parser the function to convert the string into a number
     * @param <T> the type of the number
     * @return the parsed number, or null if parsing fails
     */
    private static <T> T parseNumber(String string, Function<String, T> parser) {
        try {
            return parser.apply(string);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
