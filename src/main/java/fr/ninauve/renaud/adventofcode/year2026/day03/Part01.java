package fr.ninauve.renaud.adventofcode.year2026.day03;

import java.util.List;

public class Part01 {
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
}
