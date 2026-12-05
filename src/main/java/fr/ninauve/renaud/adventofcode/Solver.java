package fr.ninauve.renaud.adventofcode;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.util.List;

public class Solver {
    private static final Problem PROBLEM = new Problem(2026, 5, 1);

    void main() throws ClassNotFoundException, URISyntaxException, IOException, NoSuchMethodException, InvocationTargetException, IllegalAccessException, InstantiationException {
        int year = PROBLEM.year();
        String day = new DecimalFormat("00").format(PROBLEM.day());
        List<String> input = Files.readAllLines(Path.of(Solver.class.getResource("/year" + year + "/day" + day + "/input.txt").toURI()));
        Class<?> partClass = Class.forName("fr.ninauve.renaud.adventofcode.year" + year + ".day" + day + ".Part0" + PROBLEM.part());
        Constructor<?> noArgsConstructor = partClass.getConstructor();
        Object partInstance = noArgsConstructor.newInstance();
        Method solve = partClass.getDeclaredMethod("solve", List.class);
        String result = solve.invoke(partInstance, input).toString();
        System.out.println(result);
    }

    record Problem(int year, int day, int part) {
    }
}