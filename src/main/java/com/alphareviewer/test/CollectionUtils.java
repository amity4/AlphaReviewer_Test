package com.alphareviewer.test;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Basic utility for handling collections in Java 1.8.
 */
public class CollectionUtils {
    public static List<String> filterNotEmpty(List<String> input) {
        return input.stream()
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.toList());
    }
}
