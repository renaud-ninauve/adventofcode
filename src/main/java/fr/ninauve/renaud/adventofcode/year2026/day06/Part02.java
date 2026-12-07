package fr.ninauve.renaud.adventofcode.year2026.day06;

import java.util.List;

public class Part02 {
    private List<List<String>> grid;

    public long solve(List<String> input) {
        Part01 part01 = new Part01();
        part01.solve(input);
        grid = part01.getGrid();

        RowCol target1 = new RowCol(47, 30);
        RowCol target2 = new RowCol(29, 59);
        RowCol target3 = new RowCol(56, 35);
        double angle = angle(new Vector(target2, target1), new Vector(target2, target3));
        return 0L;
    }

    record RowCol(int row, int col) {
    }

    record Vector(RowCol src, RowCol dst) {
        int row() {
            return dst.row() - src.row();
        }

        int col() {
            return dst.col() - src.col();
        }

        double magnitude() {
            return Math.sqrt(row() * row() + col() * col());
        }
    }

    private double angle(Vector a, Vector b) {
        double dot = a.row() * b.row() + a.col() * b.col();
        double cross = a.row() * b.col() - a.col() * b.row();
        return Math.toDegrees(Math.atan2(cross, dot));
        //double cos = dot / a.magnitude() * b.magnitude();
        //return Math.acos(cos);
    }
}
