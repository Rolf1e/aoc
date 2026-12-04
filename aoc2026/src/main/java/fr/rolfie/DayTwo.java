package fr.rolfie;

public class DayTwo {

    static String program1 = "obbvb"; // 16
    static String program2 = "roygbv"; // 11
    static String program3 = "vbgyor"; // 30
    static String program4 = "vvvvvv"; // 35


    static String waypointsPattern = "roygbvroygbv";
    static int halfOfWaypointsPattern = waypointsPattern.length() / 2;

    private static int computeJump(char current, char target, String pattern) {
        final var start = pattern.indexOf(current);
        final var substring = pattern.substring(start, pattern.indexOf(target, start + 1));
        return substring.length();
    }

    private static void partOne(String input) {
        var sumJump = 0;
        var currentIndex = 0;
        var current = waypointsPattern.charAt(currentIndex);
        for (var c : input.toCharArray()) {
            final var jump = computeJump(current, c, waypointsPattern);
            sumJump += jump;
            currentIndex += jump;

            if (currentIndex >= halfOfWaypointsPattern) {
                currentIndex -= halfOfWaypointsPattern;
            }

            current = waypointsPattern.charAt(currentIndex);
        }
        IO.println(sumJump);
    }

    static String program5 = "rybryb"; // rrbbyy => 32
    static String program6 = "vrvbvg"; // rvvvbg => 33
    static String program7 = "groovyyoyo"; //  => 55
    static String program8 = "roygbvroygbvroygbv"; // => 103

    private static String computeDistances(char c) {
        return switch (c) {
            case 'r' -> "oygbvr";
            case 'o' -> "ygbvro";
            case 'y' -> "gbvroy";
            case 'g' -> "bvroyg";
            case 'b' -> "vroygb";
            case 'v' -> "roygbv";
            default -> throw new IllegalArgumentException();
        };
    }

    private static String rearranged(String input) {
        final int endSize = input.length() + 1;
        final StringBuilder rearranged = new StringBuilder("r");

        int idx = 0;
        while (rearranged.length() != endSize) {
            final char c = rearranged.charAt(idx);
            final String distances = computeDistances(c);
            for (int i = 5; i >= 0; i--) {
                final char bestLetter = distances.charAt(i);
                if (input.contains(bestLetter + "")) {
                    rearranged.append(bestLetter);
                    input = input.replaceFirst(bestLetter + "", "");
                    break;
                }
            }
            idx++;
        }

        return rearranged.substring(1);
    }

    private static void partTwo(String input) {
        var rearranged = rearranged(input);
        IO.println(input + " => " + rearranged);
        partOne(rearranged);
    }


    public static void main() {
        IO.println("Part 1");
        partOne(program1);
        partOne(program2);
        partOne(program3);
        partOne(program4);

        IO.println("Part 2");
        partTwo(program5);
        partTwo(program6);
        partTwo(program7);
        partTwo(program8);
    }

}
