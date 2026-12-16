package fr.ninauve.renaud.adventofcode.year2026.day06;

import org.apache.commons.geometry.euclidean.twod.Vector2D;
import org.apache.commons.geometry.euclidean.twod.rotation.Rotation2D;

import java.util.List;
import java.util.Objects;

public class Part02 {
    private List<List<String>> grid;
    private Vector2D v2026;
    private Vector2D src1;
    private Vector2D src2;
    private Vector2D src3;
    private List<Double> srcAngles;
    private Vector2D target1 = Vector2D.parse("(47,30)");
    private Vector2D target2 = Vector2D.parse("(29,59)");
    private Vector2D target3 = Vector2D.parse("(56,35)");
    private List<Double> targetAngles;

    public String solve(List<String> input) {
        Part01 part01 = new Part01();
        part01.solve(input);
        grid = part01.getGrid();
        findIds();
        computeAngles();

        if (!targetAngles.equals(srcAngles)) {
            return "should flip";
        }

        double angle = angle(src2.subtract(src1), target2.subtract(target1));
        Rotation2D rotation = Rotation2D.of(angle);

        Vector2D src0 = src1.add(src2).add(src3).multiply(1d / 3);
        Vector2D target0 = target1.add(target2).add(target3).multiply(1d / 3);
        Vector2D translation = target0.subtract(rotation.apply(src0));
        Vector2D target2026 = rotation.apply(v2026).add(translation);
        return ((long) target2026.getX()) + "," + ((long) target2026.getY());
    }

    private double angle(Vector2D a, Vector2D b) {
        double cross = a.getX() * b.getY() - a.getY() * b.getX();
        double dot = a.dot(b);
        return Math.atan2(cross, dot);
    }

    private void findIds() {
        for (int row = 0; row < grid.size(); row++) {
            for (int col = 0; col < grid.getFirst().size(); col++) {
                String id = grid.get(row).get(col);
                String coords = "(" + row + "," + col + ")";
                Vector2D vector = Vector2D.parse(coords);
                if (Objects.equals(id, "1")) {
                    src1 = vector;
                } else if (Objects.equals(id, "2")) {
                    src2 = vector;
                } else if (Objects.equals(id, "3")) {
                    src3 = vector;
                } else if (Objects.equals(id, "2026")) {
                    v2026 = vector;
                }
            }
        }
    }

    private void computeAngles() {
        Vector2D src12 = src2.subtract(src1);
        Vector2D src13 = src3.subtract(src1);
        double srcAngle1 = src12.angle(src13);

        Vector2D src21 = src1.subtract(src2);
        Vector2D src23 = src3.subtract(src2);
        double srcAngle2 = src21.angle(src23);

        Vector2D src31 = src1.subtract(src3);
        Vector2D src32 = src2.subtract(src3);
        double srcAngle3 = src31.angle(src32);
        srcAngles = List.of(srcAngle1, srcAngle2, srcAngle3);

        Vector2D target12 = target2.subtract(target1);
        Vector2D target13 = target3.subtract(target1);
        double targetAngle1 = target12.angle(target13);

        Vector2D target21 = target1.subtract(target2);
        Vector2D target23 = target3.subtract(target2);
        double targetAngle2 = target21.angle(target23);

        Vector2D target31 = target1.subtract(target3);
        Vector2D target32 = target2.subtract(target3);
        double targetAngle3 = target31.angle(target32);
        targetAngles = List.of(targetAngle1, targetAngle2, targetAngle3);
    }
}
