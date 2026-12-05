package fr.ninauve.renaud.adventofcode.year2026.day05;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Part01 {
    Set<Long> result = new HashSet<>();
    List<Button> buttons = null;

    public long solve(List<String> input) {
        result.add(0L);
        buttons = Button.parse(input.getFirst());
        for (int i = 1; i <= 3; i++) {
            tryAllButtons();
        }
        return result.stream()
                .mapToLong(Long::longValue)
                .sum();
    }

    private void tryAllButtons() {
        result = buttons.stream()
                .flatMap(button ->
                        result.stream().map(button::apply)
                ).collect(Collectors.toSet());
    }
}
