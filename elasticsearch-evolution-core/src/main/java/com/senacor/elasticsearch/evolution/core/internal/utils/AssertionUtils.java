package com.senacor.elasticsearch.evolution.core.internal.utils;

import java.util.Collection;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * @author Andreas Keefer
 */
public class AssertionUtils {

    private AssertionUtils() {
    }

    public static String requireNotEmpty(String obj, String message, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String requireNotBlank(String obj, String message, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<?> requireNotEmpty(Collection<?> obj, String message, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T requireCondition(T value, Predicate<T> predicate, String message, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
