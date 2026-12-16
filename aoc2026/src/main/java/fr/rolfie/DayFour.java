package fr.rolfie;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class DayFour {

    // 3 + 2 + 5 + 4 + 1 + 1
    static String inputs = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """;
    static String inputs2 = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r""";

    static void partOne(String input) {
        int total = 0;
        for (var row : input.split("\n")) {
            total += findFewestSliceLength(row);
        }
        IO.println("total is :" + total);
    }

    static Stream<String> slice(String str, int size) {
        return IntStream.range(0, str.length())
                .filter(i -> i % size == 0)
                .mapToObj(i -> str.substring(i, Math.min(i + size, str.length())));
    }

    private static Optional<String> doesItWork(String row, int sliceSize) {
        final var pattern = new StringBuilder();

        final var slices = slice(row, sliceSize).toList();
        for (int sliceNumber = 0; sliceNumber < sliceSize; sliceNumber++) {
            final var column = getColumn(slices, sliceNumber);
            final var distinctChars = column.chars().distinct().collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();

            if (1 == distinctChars.length()) {
                pattern.append(distinctChars);
            } else if (2 == distinctChars.length() && distinctChars.contains("?")) {
                pattern.append(distinctChars.replace("?", ""));
            } else {
                return Optional.empty();
            }

        }
        return Optional.of(pattern.toString());
    }

    private static String getColumn(List<String> slices, int index) {
        return slices.stream()
                .map(s -> {
                    try {
                        return s.charAt(index);
                    } catch (IndexOutOfBoundsException e) {
                        return '?';
                    }
                })
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }

    private static int findFewestSliceLength(String row) {
        int sliceSize = 1;
        while (sliceSize <= row.length()) {
            final Optional<String> pattern = doesItWork(row, sliceSize);
            if (pattern.isPresent()) {
                IO.println(row + " FOUND: " + pattern.get());
                return sliceSize;
            }
            sliceSize++;
        }

        return -1;
    }

    static void partTwo(String input) {
        final String replace = input.replace("\n", "");
        var total = findFewestSliceLength(replace);
        IO.println("total is :" + total);
    }

    static void main() {
        partOne(inputs);
        partTwo(inputs2);
    }
}
