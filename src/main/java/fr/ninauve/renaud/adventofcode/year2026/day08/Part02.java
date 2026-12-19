package fr.ninauve.renaud.adventofcode.year2026.day08;

import java.util.List;

public class Part02 {
    private static final long MIN_N = 0L;
    private static final long MAX_N = 1_000_000_000L;
    private String seed;

    public String solve(List<String> input) {
        seed = input.getFirst().split(":")[1].trim();
        long passwordStart = Integer.parseInt(input.get(1).split(":")[1].trim()) - 1 + 100_000_000_000_000L;
        long passwordLength = Integer.parseInt(input.get(2).split(":")[1].trim());
        StringBuilder sb = new StringBuilder();
        for (long i = passwordStart; i < passwordStart + passwordLength; i++) {
            sb.append(charAt(i));
        }
        return sb.toString();
    }

    private char charAt(long index) {
        if (index < seed.length()) {
            return seed.charAt((int) index);
        }
        long n = findN(index + 1);
        long suffixStart = size(n - 1);
        long suffixIndex = index - suffixStart;
        return charAt(2 * n - 2 - suffixIndex);
    }

    private long findN(long targetSize) {
        long minN = MIN_N;
        long maxN = MAX_N;
        while (maxN - minN > 1) {
            long middle = (minN + maxN) / 2;
            long middleSize = size(middle);
            if (middleSize < targetSize) {
                minN = middle;
            } else if (middleSize == targetSize) {
                return middle;
            } else {
                maxN = middle;
            }
        }
        return maxN;
    }

    private long size(long n) {
        return (long) (seed.length() + (((double) n + 1) / 2) * n);
    }
}
