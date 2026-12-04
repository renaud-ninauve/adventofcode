package fr.ninauve.renaud.adventofcode.year2026.day04;

import java.util.ArrayList;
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
        for(String prefix: prefixes) {
            int repeat = (int) Math.ceil(((double) input.length()) / prefix.length());
            String repeated = prefix.repeat(repeat).substring(0, input.length());
            if (repeated.equals(input)) {
                return prefix.length();
            }
        }
        return 0L;
    }
}
