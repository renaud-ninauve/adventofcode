package fr.ninauve.renaud.adventofcode.year2026.day06;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Part01 {
    public List<List<String>> getGrid() {
        return grid;
    }

    Map<String, NavigableSet<String>> links;
    List<List<String>> grid = new ArrayList<>();

    public String solve(List<String> input) {
        parseLinks(input);
        readFirstRow();
        readRowsBellow();
        int nbRows = grid.size();
        int nbCols = grid.getFirst().size();
        int middleRow = nbRows / 2;
        int middleCol = nbCols / 2;
        return grid.get(middleRow).get(middleCol);
    }

    private void parseLinks(List<String> input) {
        record Link(String start, String end) {
        }
        links = input.stream()
                .flatMap(line -> {
                    String[] splitted = line.split("-");
                    String start = splitted[0];
                    return Arrays.stream(splitted[1].split(","))
                            .flatMap(end -> Stream.of(new Link(start, end), new Link(end, start)));
                }).collect(Collectors.groupingBy(Link::start, Collectors.mapping(Link::end, Collectors.toCollection(TreeSet::new))));
    }

    private void readFirstRow() {
        List<String> topRow = new ArrayList<>();
        String topLeft = links.entrySet()
                .stream()
                .filter(l -> l.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .min(Comparator.naturalOrder())
                .orElseThrow();
        topRow.add(topLeft);
        String current = topLeft;
        String previous = null;
        do {
            NavigableSet<String> neighbours = links.get(current);
            for (String neighbour : neighbours) {
                if (neighbour.equals(previous) || links.get(neighbour).size() > 3) {
                    continue;
                }
                previous = current;
                current = neighbour;
                topRow.add(current);
                break;
            }
        } while (links.get(current).size() > 2);
        grid.add(topRow);
    }

    private void readRowsBellow() {
        List<String> newRow = new ArrayList<>();
        List<String> lastRow = grid.getLast();
        List<String> beforeLastRow = grid.size() > 1 ? grid.get(grid.size() - 2) : List.of();
        for (String value : lastRow) {
            NavigableSet<String> neighbours = links.get(value);
            Optional<String> nextValue = neighbours.stream()
                    .filter(v -> !lastRow.contains(v) && !beforeLastRow.contains(v))
                    .findFirst();
            if (nextValue.isEmpty()) {
                return;
            }
            newRow.add(nextValue.get());
        }
        grid.add(newRow);
        readRowsBellow();
    }
}
