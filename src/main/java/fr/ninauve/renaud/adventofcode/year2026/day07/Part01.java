package fr.ninauve.renaud.adventofcode.year2026.day07;

import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Between;
import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Delta;
import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Position;

import java.util.*;
import java.util.stream.Collectors;

public class Part01 {
    private static final String ROOT = "SHOVEL";

    Map<String, List<Instruction>> instructions;

    public String solve(List<String> input) {
        this.instructions = Instruction.parse(input);

        Set<String> nodes = nodes();
        List<Equation> equations = equations(nodes);
        List<Equation> solved = solveEquations(equations);
        Value result = solved.stream()
                .filter(e -> e.terms.keySet().equals(Set.of(ROOT)))
                .map(e -> e.result)
                .findFirst()
                .orElseThrow();
        return ((long) result.x()) + "," + ((long) result.y());
    }

    private Set<String> nodes() {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(ROOT);
        while (!queue.isEmpty()) {
            String parent = queue.poll();
            visited.add(parent);
            List<Instruction> currentInstructions = instructions.get(parent);
            Set<String> children = currentInstructions.stream()
                    .map(Instruction::nodes)
                    .flatMap(List::stream)
                    .filter(n -> !visited.contains(n))
                    .collect(Collectors.toSet());
            queue.addAll(children);
        }
        return visited;
    }

    private List<Equation> equations(Set<String> nodes) {
        return nodes.stream()
                .map(instructions::get)
                .flatMap(List::stream)
                .distinct()
                .map(instruction -> switch (instruction) {
                    case Position(String id, long x, long y) -> new Equation(Map.of(id, 1L), new Value(x, y));
                    case Delta(String to, String from, long deltaX, long deltaY) ->
                            new Equation(Map.of(to, 1L, from, -1L), new Value(deltaX, deltaY));
                    case Between(String middle, String a, String b) ->
                            new Equation(Map.of(middle, 2L, a, -1L, b, -1L), new Value(0, 0));
                }).toList();
    }

    private List<Equation> solveEquations(List<Equation> init) {
        LinearSystem linearSystem = new LinearSystem(init);
        linearSystem.solve();
        return linearSystem.equations;
    }

    static class LinearSystem {
        final List<Equation> equations;
        int current = 0;

        LinearSystem(List<Equation> init) {
            this.equations = new ArrayList<>(init);
            equations.sort(Comparator.comparing(Equation::isSolved).reversed());
        }

        void solve() {
            while (current < equations.size()) {
                Equation solved = equations.get(current);
                String solvedKey = solved.terms.keySet().stream().findFirst().orElseThrow();
                Value solvedValue = solved.result;
                for (int i = current + 1; i < equations.size(); i++) {
                    Equation equation = equations.get(i);
                    if (equation.isSolved()) {
                        continue;
                    }
                    Long coeff = equation.terms.getOrDefault(solvedKey, 0L);
                    Value newResult = equation.result.add(solvedValue.mult(-coeff));
                    equation.terms.remove(solvedKey);
                    equation.result = newResult;
                    if (equation.terms.size() == 1) {
                        equation.normalize();
                    }
                }

                equations.sort(Comparator.comparing(Equation::isSolved).reversed());
                current++;
            }
        }
    }

    static class Equation {
        Map<String, Long> terms;
        Value result;

        public Equation(Map<String, Long> terms, Value result) {
            this.terms = new HashMap<>(terms);
            this.result = result;
        }

        boolean isSolved() {
            return terms.size() == 1;
        }

        public void normalize() {
            if (!isSolved()) {
                throw new IllegalArgumentException();
            }
            long coeff = terms.values().stream().findFirst().orElseThrow();
            result = result.mult(1.0 / coeff);
        }
    }

    record Value(double x, double y) {
        Value mult(double factor) {
            return new Value(x * factor, y * factor);
        }

        Value add(Value other) {
            return new Value(x + other.x(), y + other.y());
        }
    }
}
