package fr.ninauve.renaud.adventofcode.year2026.day02;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Part02 {
    static final Map<Integer, Integer> COLORS_ORDER = new HashMap<>();

    static {
        COLORS_ORDER.put((int) 'r', 0);
        COLORS_ORDER.put((int) 'v', 1);
        COLORS_ORDER.put((int) 'b', 2);
        COLORS_ORDER.put((int) 'g', 3);
        COLORS_ORDER.put((int) 'y', 4);
        COLORS_ORDER.put((int) 'o', 5);
    }

    public long solve(List<String> input) {
        List<Integer> colors = input.getFirst()
                .chars()
                .boxed()
                .sorted(Comparator.comparing(COLORS_ORDER::get))
                .toList();
        String colorsString = colors.stream()
                .map(Character::toString)
                .collect(Collectors.joining());
        return new Part01().solve(List.of(colorsString));
    }
}
