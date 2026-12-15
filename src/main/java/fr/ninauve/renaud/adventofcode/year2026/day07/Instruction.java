package fr.ninauve.renaud.adventofcode.year2026.day07;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

sealed interface Instruction {
    Pattern POSITION = Pattern.compile("(\\S+) is at (\\d+),(\\d+)");
    Pattern DELTA = Pattern.compile("(\\S+) is ([+-]\\d+),([+-]\\d+) from (\\S+)");
    Pattern BETWEEN = Pattern.compile("(\\S+) is between (\\S+) and (\\S+)");

    static Map<String, List<Instruction>> parse(List<String> input) {
        return input.stream()
                .map(line -> {
                    {
                        Matcher matcher = POSITION.matcher(line);
                        if (matcher.matches()) {
                            String id = matcher.group(1);
                            long x = Long.parseLong(matcher.group(2));
                            long y = Long.parseLong(matcher.group(3));
                            return new Position(id, x, y);
                        }
                    }
                    {
                        Matcher matcher = DELTA.matcher(line);
                        if (matcher.matches()) {
                            String id = matcher.group(1);
                            long x = Long.parseLong(matcher.group(2));
                            long y = Long.parseLong(matcher.group(3));
                            String from = matcher.group(4);
                            return new Delta(id, from, x, y);
                        }
                    }
                    {
                        Matcher matcher = BETWEEN.matcher(line);
                        if (matcher.matches()) {
                            String id = matcher.group(1);
                            String a = matcher.group(2);
                            String b = matcher.group(3);
                            return new Between(id, a, b);
                        }
                    }
                    throw new IllegalArgumentException("unexpected instruction " + line);
                }).flatMap(instruction -> {
                    return switch (instruction) {
                        case Instruction.Between(String id, String a, String b) ->
                                Stream.of(id, a, b).map(t -> new AbstractMap.SimpleEntry<>(t, instruction));
                        case Instruction.Delta(String id, String from, long _, long _) ->
                                Stream.of(id, from).map(t -> new AbstractMap.SimpleEntry<>(t, instruction));
                        case Instruction.Position(String id, long _, long _) ->
                                Stream.of(new AbstractMap.SimpleEntry<>(id, instruction));
                    };
                }).collect(Collectors.groupingBy(Map.Entry::getKey, Collectors.mapping(Map.Entry::getValue, Collectors.toList())));
    }

    List<String> nodes();

    record Position(String id, long x, long y) implements Instruction {
        @Override
        public List<String> nodes() {
            return List.of(id);
        }
    }

    record Delta(String to, String from, long deltaX, long deltaY) implements Instruction {
        @Override
        public List<String> nodes() {
            return List.of(to, from);
        }
    }

    record Between(String middle, String a, String b) implements Instruction {
        @Override
        public List<String> nodes() {
            return List.of(middle, a, b);
        }
    }
}