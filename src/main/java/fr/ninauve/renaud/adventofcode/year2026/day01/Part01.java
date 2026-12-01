package fr.ninauve.renaud.adventofcode.year2026.day01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Gatherers;

public class Part01 {

    public static void main(String... args) throws Exception {
        List<String> input = Files.readAllLines(Path.of(Part01.class.getResource("/year2026/day01/input.txt").toURI()));
        System.out.println(Part01.solve(input));
    }

    public static long solve(List<String> input) {
        record ItemCount(long id, long count) {}
        return input.stream()
                .map(Long::valueOf)
                .gather(Gatherers.fold(HashMap<Long, Long>::new, (acc, id) -> {
                    acc.merge(id, 1L, Long::sum);
                    return acc;
                }))
                .flatMap(counts -> counts.entrySet().stream())
                .map(e -> new ItemCount(e.getKey(), e.getValue()))
                .sorted(Comparator.comparing(ItemCount::count, Comparator.reverseOrder()).thenComparing(ItemCount::id))
                .map(ItemCount::id)
                .limit(3)
                .reduce(1L, (a, b) -> a * b);
    }
}
