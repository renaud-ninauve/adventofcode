package fr.ninauve.renaud.adventofcode.year2026.day03;

import java.util.List;
import java.util.stream.Stream;

public class Part02 {
    private List<List<CellValue>> forest = null;
    private int nbCols;
    private int nbRows;
    private long nbSquares = 0;

    public long solve(List<String> input) {
        forest = input.stream()
                .map(this::toRow)
                .toList();
        nbCols = forest.getFirst().size();
        nbRows = forest.size();
        for (int row = 0; row < nbRows; row++) {
            for (int col = 0; col < nbCols; col++) {
                CellValue cellValue = forest.get(row).get(col);
                if (cellValue == CellValue.GROUND) {
                    continue;
                }
                countSquares(row, col);
                countRotatedSquares(row, col);
            }
        }
        return nbSquares;
    }

    private List<CellValue> toRow(String line) {
        return line.chars()
                .mapToObj(c -> CellValue.forSymbol(Character.toString(c)))
                .toList();
    }

    private void countSquares(int row, int col) {
        for (int right = col + 1; right < nbCols; right++) {
            CellValue topRightValue = forest.get(row).get(right);
            if (topRightValue == CellValue.GROUND) {
                continue;
            }
            int width = right - col;
            int bottom = row + width;
            if (bottom >= nbRows) {
                continue;
            }
            CellValue bottomLeftValue = forest.get(bottom).get(col);
            CellValue bottomRightValue = forest.get(bottom).get(right);
            if (bottomLeftValue == CellValue.TREE
                    && bottomRightValue == CellValue.TREE) {
                nbSquares++;
            }
        }
    }

    private void countRotatedSquares(int row0, int col0) {
        final RowCol firstCorner = new RowCol(row0, col0);
        for (int row = row0 + 1; row < nbRows; row++) {
            for (int col = col0 +1; col < nbCols; col++) {
                RowCol secondCorner = new RowCol(row, col);
                RowCol thirdCorner = secondCorner
                        .translateToOrigin(firstCorner)
                        .rotate(Math.PI/2)
                        .translateFromOrigin(firstCorner);
                RowCol fourthCorner = firstCorner
                        .translateToOrigin(secondCorner)
                        .rotate(-Math.PI/2)
                        .translateFromOrigin(secondCorner);
                List<RowCol> corners = Stream.of(secondCorner, thirdCorner, fourthCorner)
                        .toList();

                if (corners.stream().allMatch(
                        p -> p.row() < nbRows && p.row() >= 0
                                && p.col() < nbCols && p.col() >= 0
                                && forest.get(p.row()).get(p.col()) == CellValue.TREE)) {
                    nbSquares++;
                }
            }
        }
    }

    private record RowCol(int row, int col) {
        RowCol translateToOrigin(RowCol origin) {
            return new RowCol(row - origin.row, col - origin.col);
        }

        RowCol translateFromOrigin(RowCol origin) {
            return new RowCol(row + origin.row, col + origin.col);
        }

        RowCol rotate(double angle) {
            double cos = Math.cos(angle);
            double sin = Math.sin(angle);
            return new RowCol(
                    (int) Math.round(col * sin + row * cos),
                    (int) Math.round(col * cos - row * sin));
        }
    }
}
