package fr.ninauve.renaud.adventofcode.year2026.day04;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class Part01 {

    public long solve(List<String> input) {
        return input.stream()
                .mapToLong(this::solve)
                .sum();
    }

    private long solve(String input) {
        TreeSet<String> prefixes = input.chars()
                .mapToObj(Character::toString)
                .gather(Gatherers.scan(
                        () -> "",
                        (acc, c) -> acc + c))
                .collect(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(String::length))));
        for (String prefix : prefixes) {
            String matchingPrefix = replaceUnknownPrefixChar(input, prefix);
            int repeat = (int) Math.ceil(((double) input.length()) / prefix.length());
            String repeated = matchingPrefix.repeat(repeat).substring(0, input.length());
            if (repeated.matches(input.replace("?", "."))) {
                return prefix.length();
            }
        }
        return -1;
    }

    private String replaceUnknownPrefixChar(String input, String prefix) {
        String currentPrefix = prefix;
        int prefixIndex = -1;
        for (int inputIndex = 0; inputIndex < input.length(); inputIndex++) {
            prefixIndex = (prefixIndex + 1) % prefix.length();
            char inputChar = input.charAt(inputIndex);
            char prefixChar = currentPrefix.charAt(prefixIndex);
            if (prefixChar == '?' && inputChar != '?') {
                currentPrefix = setChar(currentPrefix, prefixIndex, inputChar);
            }
        }
        return currentPrefix;
    }

    private String setChar(String str, int index, char c) {
        final StringBuilder sb = new StringBuilder();
        if (index > 0) {
            sb.append(str, 0, index);
        }
        sb.append(c);
        if (str.length() > index + 1) {
            sb.append(str, index + 1, str.length());
        }
        return sb.toString();
    }
}
