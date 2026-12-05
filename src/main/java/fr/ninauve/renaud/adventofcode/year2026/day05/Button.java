package fr.ninauve.renaud.adventofcode.year2026.day05;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

sealed interface Button {
    Pattern BUTTON_PATTERN = Pattern.compile("\\[\\S+]");
    Pattern APPEND_PATTERN = Pattern.compile("\\[(\\d)]");
    Pattern MULTIPLY_PATTERN = Pattern.compile("\\[\\*(\\d)]");
    Pattern DIVIDE_PATTERN = Pattern.compile("\\[/(\\d)]");
    Pattern DELETE_PATTERN = Pattern.compile("\\[bksp]");
    Pattern OCTAL_PATTERN = Pattern.compile("\\[oct]");
    Pattern REPLACE_PATTERN = Pattern.compile("\\[(\\d)->(\\d)]");

    static List<Button> parse(String input) {
        List<Button> buttons = new ArrayList<>();
        Scanner scanner = new Scanner(input);
        while(scanner.hasNext(BUTTON_PATTERN)) {
            String next = scanner.next(BUTTON_PATTERN);
            {
                Matcher matcher = APPEND_PATTERN.matcher(next);
                if (matcher.matches()) {
                    buttons.add(new Append(Integer.parseInt(matcher.group(1))));
                    continue;
                }
            }
            {
                Matcher matcher = MULTIPLY_PATTERN.matcher(next);
                if (matcher.matches()) {
                    buttons.add(new Multiply(Integer.parseInt(matcher.group(1))));
                    continue;
                }
            }
            {
                Matcher matcher = DIVIDE_PATTERN.matcher(next);
                if (matcher.matches()) {
                    buttons.add(new Divide(Integer.parseInt(matcher.group(1))));
                    continue;
                }
            }
            {
                Matcher matcher = DELETE_PATTERN.matcher(next);
                if (matcher.matches()) {
                    buttons.add(new DeleteLast());
                    continue;
                }
            }
            {
                Matcher matcher = OCTAL_PATTERN.matcher(next);
                if (matcher.matches()) {
                    buttons.add(new Octal());
                    continue;
                }
            }
            {
                Matcher matcher = REPLACE_PATTERN.matcher(next);
                if (matcher.matches()) {
                    int fromDigit = Integer.parseInt(matcher.group(1));
                    int toDigit = Integer.parseInt(matcher.group(2));
                    buttons.add(new Replace(fromDigit, toDigit));
                    continue;
                }
            }
        }
        return buttons;
    }

    long apply(long value);

    record Append(int digit) implements Button {
        @Override
        public long apply(long value) {
            return Long.parseLong(Long.toString(value) + digit);
        }
    }

    record Multiply(int digit) implements Button {

        @Override
        public long apply(long value) {
            return value * digit;
        }
    }

    record Divide(int digit) implements Button {

        @Override
        public long apply(long value) {
            return value / digit;
        }
    }

    record Replace(int fromDigit, int toDigit) implements Button {

        @Override
        public long apply(long value) {
            return Long.parseLong(Long.toString(value).replace("" + fromDigit, "" + toDigit));
        }
    }

    record DeleteLast() implements Button {

        @Override
        public long apply(long value) {
            String valueStr = Long.toString(value);
            String result = valueStr.substring(0, valueStr.length() - 1);
            return result.isEmpty() ? 0L : Long.parseLong(result);
        }
    }

    record Octal() implements Button {

        @Override
        public long apply(long value) {
            return Long.parseLong(Long.toOctalString(value));
        }
    }
}
