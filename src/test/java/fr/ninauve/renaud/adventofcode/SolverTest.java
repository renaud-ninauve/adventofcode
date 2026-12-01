package fr.ninauve.renaud.adventofcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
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
    void should_solve(Path inputFile, Path expectedFile) throws ClassNotFoundException, NoSuchMethodException, IOException, InvocationTargetException, IllegalAccessException {
        final String year = expectedFile.getParent().getParent().getFileName().toString();
        final String day = expectedFile.getParent().getFileName().toString();
        final String packageName =
                String.join(".",
                        "fr.ninauve.renaud.adventofcode", year, day);
        final String expectedFileName = expectedFile.getFileName().toString();
        final String part = expectedFileName.substring("expected".length(), "expected".length() + 2);
        final Class<?> partClass = Class.forName(packageName + ".Part" + part);
        final Method solve = partClass.getDeclaredMethod("solve", List.class);

        List<String> input = Files.readAllLines(inputFile);
        String expected = Files.readString(expectedFile);

        String actual = solve.invoke(partClass, input).toString();

        assertThat(actual).isEqualTo(expected);
    }
}
