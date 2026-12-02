package fr.ninauve.renaud.adventofcode.year2026.day02;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part01 {
    private static final Map<Integer, Integer> COLORS = new HashMap<>();

    static {
        COLORS.put((int) 'r', 0);
        COLORS.put((int) 'o', 1);
        COLORS.put((int) 'y', 2);
        COLORS.put((int) 'g', 3);
        COLORS.put((int) 'b', 4);
        COLORS.put((int) 'v', 5);
    }

    public long solve(List<String> input) {
        Position start = new Position(0L, 0);
        return input.getFirst()
                .chars()
                .mapToObj(COLORS::get)
                .reduce(start, (currentPosition, nextColor) -> {
                    int currentColor = currentPosition.color();
                    long total = currentPosition.total();
                    if (nextColor < currentColor) {
                        int distance = (6 - currentColor) + nextColor;
                        return new Position(total + distance, nextColor);
                    } else if (nextColor == currentColor) {
                        return new Position(total + 6, nextColor);
                    } else {
                        long distance = nextColor - currentColor;
                        return new Position(total + distance, nextColor);
                    }
                }, (a, b) -> b).total();
    }

    private record Position(long total, int color) {
    }
}
