package fr.ninauve.renaud.adventofcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class SolverTest {
    private static final Path TEST_RESOURCES = Path.of("src/test/resources");

    static Stream<Arguments> should_solve() throws IOException {
        return Files.walk(TEST_RESOURCES)
                .filter(f -> f.getFileName().toString().startsWith("expected"))
                .map(SolverTest::fromExpectedFile)
                .sorted(Comparator.comparing(Scenario::name))
                .map(scenario -> Arguments.of(scenario.name(), scenario));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    void should_solve(String name, Scenario scenario) throws ClassNotFoundException, NoSuchMethodException, IOException, InvocationTargetException, IllegalAccessException, InstantiationException {
        String year = scenario.year();
        String day = scenario.day();
        String part = scenario.part();
        final String packageName =
                String.join(".",
                        "fr.ninauve.renaud.adventofcode", year, day);
        final Class<?> partClass = Class.forName(packageName + ".Part" + part);
        final Constructor<?> partConstructor = partClass.getConstructor();
        Object partInstance = partConstructor.newInstance();
        List<String> input = Files.readAllLines(scenario.inputFile());
        String expected = Files.readString(scenario.expectedFile());

        final Method solve = partClass.getDeclaredMethod("solve", List.class);
        String actual = solve.invoke(partInstance, input).toString();

        assertThat(actual).isEqualTo(expected);
    }

    private static Scenario fromExpectedFile(Path expectedFile) {
        final Path inputFile = expectedFile.getParent().resolve("input.txt");
        final String year = findFolderMatching(expectedFile, "year\\d{4}");
        final String day = findFolderMatching(expectedFile, "day\\d{2}");
        final String part = findFolderMatching(expectedFile, "part\\d{2}").substring("part".length());
        final String testFolder = expectedFile.getParent().getFileName().toString();
        final String testName = String.join("-", year, day, part, testFolder);
        return new Scenario(testName, year, day, part, inputFile, expectedFile);
    }

    private record Scenario(String name, String year, String day, String part, Path inputFile, Path expectedFile) {
    }

    private static String findFolderMatching(Path file, String regex) {
        for (int i = file.getNameCount() - 1; i > 0; i--) {
            String name = file.getName(i).getFileName().toString();
            if (name.matches(regex)) {
                return name;
            }
        }
        throw new IllegalArgumentException("failed to find folder matching " + regex + " in path " + file);
    }
}
