package fr.ninauve.renaud.adventofcode.year2026.day08;

import java.util.List;

public class Part01 {

    public String solve(List<String> input) {
        String seed = input.getFirst().split(":")[1].trim();
        int passwordStart = Integer.parseInt(input.get(1).split(":")[1].trim()) - 1;
        int passwordLength = Integer.parseInt(input.get(2).split(":")[1].trim());
        StringBuilder sb = new StringBuilder(seed);
        int n = 0;
        while (sb.length() < passwordStart + passwordLength) {
            n++;
            for (int i = n-1; i >= 0; i--) {
                sb.append(sb.charAt(n + i - 1));
            }
        }
        return sb.substring(passwordStart, passwordStart + passwordLength);
    }
}
