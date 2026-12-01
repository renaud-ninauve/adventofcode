package fr.ninauve.renaud.adventofcode.year2026.day01;

import fr.ninauve.renaud.adventofcode.year2025.day01.NormalizedDial;
import fr.ninauve.renaud.adventofcode.year2025.day01.Rotation;
import fr.ninauve.renaud.adventofcode.year2025.day01.Rotation.LeftRotation;
import fr.ninauve.renaud.adventofcode.year2025.day01.Rotation.RightRotation;
import fr.ninauve.renaud.adventofcode.year2025.day01.Rotation.Rotated;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

import static fr.ninauve.renaud.adventofcode.year2025.day01.Rotation.rotate;
import static java.lang.Integer.parseInt;

public class Part01 {

    public static void main(String... args) throws Exception {
        List<String> input = Files.readAllLines(Path.of(Part01.class.getResource("/year2026/day01/input.txt").toURI()));
        System.out.println(Part01.solve(input));
    }

    public static long solve(List<String> input) {
        record ItemCount(long id, long count) {}
        List<ItemCount> counts = input.stream()
                .map(Long::valueOf)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .map(e -> new ItemCount(e.getKey(), e.getValue()))
                .toList();

        TreeSet<ItemCount> sorted =
                new TreeSet<>(Comparator.comparing(ItemCount::count, Comparator.reverseOrder()).thenComparing(ItemCount::id));
        sorted.addAll(counts);
        return sorted.stream()
                .map(ItemCount::id)
                .limit(3)
                .reduce(1L, (a, b) -> a * b);
    }
}
