package fr.ninauve.renaud.adventofcode.year2026.day05;

import java.util.*;
import java.util.stream.Collectors;

public class Part02 {
    List<Button> buttons = null;

    public long solve(List<String> input) {
        buttons = Button.parse(input.getFirst());
        Set<Long> visited = new HashSet<>();
        Queue<Long> queue = new LinkedList<>();
        queue.add(0L);
        while (!queue.isEmpty()) {
            Long value = queue.poll();
            if (!visited.add(value)) {
                continue;
            }
            Set<Long> results = tryAllButtons(value);
            queue.addAll(results);
        }
        return visited.stream()
                .mapToLong(Long::longValue)
                .sum();
    }

    private Set<Long> tryAllButtons(long value) {
        return buttons.stream()
                .map(button -> button.apply(value))
                .filter(r -> Long.toString(r).length() <= 4)
                .collect(Collectors.toSet());
    }
}
