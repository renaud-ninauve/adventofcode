package fr.ninauve.renaud.adventofcode.year2026.day07;

import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Between;
import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Delta;
import fr.ninauve.renaud.adventofcode.year2026.day07.Instruction.Position;
import org.ojalgo.matrix.MatrixR064;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Part02 {
    private static final String ROOT = "X";

    Map<String, List<Instruction>> instructions;
    Map<String, Integer> indexByNode;
    Map<Integer, String> nodeByIndex;
    List<Equation> equations;

    public String solve(List<String> input) {
        this.instructions = Instruction.parse(input);
        Set<String> nodes = nodes();
        indexNodes(nodes);
        buildEquations();
        Map<String, Double> xResults = solveEquations(Value::x);
        Map<String, Double> yResults = solveEquations(Value::y);
        long x = xResults.get(ROOT).longValue();
        long y = yResults.get(ROOT).longValue();
        return x + "," + y;
    }

    private void indexNodes(Set<String> nodes) {
        List<String> nodeList = new ArrayList<>(nodes());
        indexByNode = new HashMap<>();
        nodeByIndex = new HashMap<>();
        for (int i = 0; i < nodeList.size(); i++) {
            String node = nodeList.get(i);
            indexByNode.put(node, i);
            nodeByIndex.put(i, node);
        }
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

    private void buildEquations() {
        equations = indexByNode.keySet().stream()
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

    private Map<String, Double> solveEquations(Function<Value, Double> getter) {
        double[][] matrix = new double[equations.size()][];
        double[] result = new double[equations.size()];
        for (int row = 0; row < equations.size(); row++) {
            Equation equation = equations.get(row);
            matrix[row] = new double[indexByNode.size()];
            for (int i = 0; i < indexByNode.size(); i++) {
                String node = nodeByIndex.get(i);
                Long coeff = equation.terms.getOrDefault(node, 0L);
                matrix[row][i] = coeff;
            }
            result[row] = getter.apply(equation.result);
        }
        MatrixR064 a = MatrixR064.FACTORY.rows(matrix);
        MatrixR064 b = MatrixR064.FACTORY.column(result);
        MatrixR064 x = a.solve(b);
        List<Double> resultIndexes = x.asList();
        Map<String, Double> resultByNode = new HashMap<>();
        for (int i = 0; i < resultIndexes.size(); i++) {
            Double nodeResult = resultIndexes.get(i);
            String node = nodeByIndex.get(i);
            resultByNode.put(node, nodeResult);
        }
        return resultByNode;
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
