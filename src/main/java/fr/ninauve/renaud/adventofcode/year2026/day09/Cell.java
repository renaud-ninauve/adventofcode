package fr.ninauve.renaud.adventofcode.year2026.day09;

import java.util.Arrays;
import java.util.List;

sealed interface Cell {

    static Cell[][] parse(List<String> input) {
        Cell[][] grid = new Cell[input.size()][];
        for (int row = 0; row < input.size(); row++) {
            String line = input.get(row);
            grid[row] = new Cell[line.length()];
            for (int col = 0; col < line.length(); col++) {
                String value = Character.toString(line.charAt(col));
                grid[row][col] = Cell.parse(value);
            }
        }
        return grid;
    }

    static Cell parse(String value) {
        return Arrays.stream(KnownCell.values())
                .filter(c -> c.value.equals(value))
                .map(Cell.class::cast)
                .findFirst()
                .orElse(new UnknownCell());
    }

    String asString();

    record UnknownCell() implements Cell {
        @Override
        public String asString() {
            return ".";
        }
    }

    enum KnownCell implements Cell {
        TOP_LEFT("J", true, false, true, false),
        TOP_RIGHT("L", true, false, false, true),
        BOTTOM_LEFT("7", false, true, true, false),
        BOTTOM_RIGHT("F", false, true, false, true),
        TOP_BOTTOM("|", true, true, false, false),
        LEFT_RIGHT("-", false, false, true, true),
        NONE("#", false, false, false, false);

        private final String value;
        private final boolean top;
        private final boolean bottom;
        private final boolean left;
        private final boolean right;

        KnownCell(String value, boolean top, boolean bottom, boolean left, boolean right) {
            this.value = value;
            this.top = top;
            this.bottom = bottom;
            this.left = left;
            this.right = right;
        }

        public boolean isConnectedToTop() {
            return top;
        }

        public boolean isConnectedToBottom() {
            return bottom;
        }

        public boolean isConnectedToLeft() {
            return left;
        }

        public boolean isConnectedToRight() {
            return right;
        }

        @Override
        public String asString() {
            return value;
        }
    }
}
