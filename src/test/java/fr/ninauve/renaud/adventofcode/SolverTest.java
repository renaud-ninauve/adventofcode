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
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class SolverTest {
    private static final Path TEST_RESOURCES = Path.of("src/test/resources");

    static Stream<Arguments> should_solve() throws IOException {
        List<Path> expectedList = Files.walk(TEST_RESOURCES)
                .filter(f -> f.getFileName().toString().startsWith("expected"))
                .sorted()
                .toList();

        return expectedList.stream()
                .map(expectedFile -> Arguments.of(expectedFile.getParent().resolve("input.txt"), expectedFile));
    }

    @ParameterizedTest
    @MethodSource
    void should_solve(Path inputFile, Path expectedFile) throws ClassNotFoundException, NoSuchMethodException, IOException, InvocationTargetException, IllegalAccessException, InstantiationException {
        final String year = findFolderMatching(expectedFile, "year\\d{4}");
        final String day = findFolderMatching(expectedFile, "day\\d{2}");
        final String packageName =
                String.join(".",
                        "fr.ninauve.renaud.adventofcode", year, day);
        final String part = findFolderMatching(expectedFile, "part\\d{2}").substring("part".length());
        final Class<?> partClass = Class.forName(packageName + ".Part" + part);
        final Constructor<?> partConstructor = partClass.getConstructor();
        Object partInstance = partConstructor.newInstance();
        List<String> input = Files.readAllLines(inputFile);
        String expected = Files.readString(expectedFile);

        final Method solve = partClass.getDeclaredMethod("solve", List.class);
        String actual = solve.invoke(partInstance, input).toString();

        assertThat(actual).isEqualTo(expected);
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
