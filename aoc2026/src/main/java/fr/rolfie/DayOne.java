package fr.rolfie;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DayOne {

    static String input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76""";

    private static Map<Integer, Long> parseInput(String input) {
        return Arrays.stream(input.split("\n"))
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    private static BigInteger sortAndCompute(String input, Comparator<Map.Entry<Integer, Long>> comparator) {
        return parseInput(input)
                .entrySet()
                .stream()
                .sorted(comparator)
                .limit(3)
                .map(e -> BigInteger.valueOf(e.getKey()))
                .reduce(BigInteger.ONE, BigInteger::multiply);
    }

    private static void partOne(String input) {
        final BigInteger result = sortAndCompute(input, Map.Entry.comparingByValue(Comparator.reverseOrder()));
        IO.println("Part one: " + result);
    }

    private static void partTwo(String input) {
        final BigInteger result = sortAndCompute(input, Map.Entry.comparingByValue());
        IO.println("Part two: " + result);
    }


    public static void main() {
        partOne(input);
        partTwo(input);
    }

}
