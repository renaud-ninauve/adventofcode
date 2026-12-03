package fr.ninauve.renaud.adventofcode.year2026.day03;

import java.util.Arrays;
import java.util.Objects;

public enum CellValue {
    TREE("#"), GROUND(".");

    private final String symbol;

    private CellValue(String symbol) {
        this.symbol = symbol;
    }

    public static CellValue forSymbol(String symbol) {
        return Arrays.stream(CellValue.values())
                .filter(v -> Objects.equals(v.symbol, symbol))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("unexpected symbol '" + symbol + "'"));
    }
}