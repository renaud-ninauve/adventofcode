package fr.ninauve.renaud.adventofcode.year2026.day09;

import fr.ninauve.renaud.adventofcode.year2026.day09.Cell.KnownCell;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Part01 {
    private Cell[][] grid;
    private int nbRows;
    private int nbCols;

    public String solve(List<String> input) {
        grid = Cell.parse(input);
        nbRows = grid.length;
        nbCols = grid[0].length;
        int changeCount;
        do {
            changeCount = 0;
            for (int row = 0; row < nbRows; row++) {
                for (int col = 0; col < nbCols; col++) {
                    Cell cell = grid[row][col];
                    if (cell instanceof KnownCell) {
                        continue;
                    }
                    final Set<Position> blocked = new HashSet<>();
                    final Set<Position> connected = new HashSet<>();
                    if (row == 0) {
                        blocked.add(Position.TOP);
                    } else if (grid[row - 1][col] instanceof KnownCell topCell) {
                        Set<Position> positions = topCell.isConnectedToBottom() ? connected : blocked;
                        positions.add(Position.TOP);
                    }
                    if (row == nbRows - 1) {
                        blocked.add(Position.BOTTOM);
                    } else if (grid[row + 1][col] instanceof KnownCell bottomCell) {
                        Set<Position> positions = bottomCell.isConnectedToTop() ? connected : blocked;
                        positions.add(Position.BOTTOM);
                    }
                    if (col == 0) {
                        blocked.add(Position.LEFT);
                    } else if (grid[row][col - 1] instanceof KnownCell leftCell) {
                        Set<Position> positions = leftCell.isConnectedToRight() ? connected : blocked;
                        positions.add(Position.LEFT);
                    }
                    if (col == nbCols - 1) {
                        blocked.add(Position.RIGHT);
                    } else if (grid[row][col + 1] instanceof KnownCell rightCell) {
                        Set<Position> positions = rightCell.isConnectedToLeft() ? connected : blocked;
                        positions.add(Position.RIGHT);
                    }

                    if (connected.size() < 2 && blocked.size() < 2) {
                        continue;
                    }
                    changeCount++;
                    final KnownCell resolvedCell;
                    if (connected.size() == 2) {
                        resolvedCell = resolveCellType(connected);
                    } else if (blocked.size() == 2) {
                        Set<Position> otherConnected = Arrays.stream(Position.values())
                                .collect(Collectors.toCollection(HashSet::new));
                        otherConnected.removeAll(blocked);
                        resolvedCell = resolveCellType(otherConnected);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    grid[row][col] = resolvedCell;
                }
            }
        } while (changeCount > 0);

        return "" + cost();
    }

    private KnownCell resolveCellType(Set<Position> connected) {
        boolean top = connected.contains(Position.TOP);
        boolean bottom = connected.contains(Position.BOTTOM);
        boolean left = connected.contains(Position.LEFT);
        boolean right = connected.contains(Position.RIGHT);
        if (top && bottom) {
            return KnownCell.TOP_BOTTOM;
        } else if (top && left) {
            return KnownCell.TOP_LEFT;
        } else if (top && right) {
            return KnownCell.TOP_RIGHT;
        } else if (bottom && left) {
            return KnownCell.BOTTOM_LEFT;
        } else if (bottom && right) {
            return KnownCell.BOTTOM_RIGHT;
        } else if (left && right) {
            return KnownCell.LEFT_RIGHT;
        } else {
            throw new IllegalArgumentException();
        }
    }

    private long cost() {
        long cost = 0L;
        for (int row = 0; row < nbRows; row++) {
            for (int col = 0; col < nbCols; col++) {
                Cell cell = grid[row][col];
                if (cell instanceof Cell.UnknownCell) {
                    continue;
                }
                long cellTypeCost = switch ((KnownCell) cell) {
                    case TOP_LEFT -> 13;
                    case TOP_RIGHT -> 11;
                    case BOTTOM_LEFT -> 7;
                    case BOTTOM_RIGHT -> 5;
                    case TOP_BOTTOM -> 2;
                    case LEFT_RIGHT -> 3;
                    case NONE -> 0L;
                };
                long locationCost = 1 + row + col * 1000L;
                cost += cellTypeCost * locationCost;
            }
        }
        return cost;
    }

    enum Position {
        TOP, BOTTOM, LEFT, RIGHT
    }
}
