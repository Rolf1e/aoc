package fr.rolfie;

import java.util.List;

public class DayThree {

    static final List<String> inputs = List.of(
            // 1
            """
                    #...#
                    .....
                    .....
                    .....
                    #...#""",
            """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....
                    """,
            """
                    .....
                    .....
                    .##..
                    .##..
                    .....""",
            """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#""",
            // 2 
            """
                    #..#
                    .##.
                    .##.
                    #..#""",
            """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#""",
            """
                    #...#..
                    .......
                    ..#...#
                    .......
                    #...#..
                    .......
                    ..#...#""",
            """
                    .##..
                    .##.#
                    .....
                    #.##.
                    ..##.""",
            // 5
            """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#""",
            // 30
            """
                    #####
                    #####
                    #####
                    #####
                    #####"""
    );

    static final List<String> inputs2 = List.of(
            // 1 (2)
            """
                    .#...
                    ....#
                    .....
                    #....
                    ...#.""",
            """
                    ..#..
                    .....
                    #...#
                    .....
                    ..#..""",
            """
                    ....#..
                    .......
                    #......
                    .......
                    ......#
                    .......
                    ..#....""",
            // 5 (2)
            """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#""",
            // 6 (2)
            """
                    #..#..#
                    .......
                    .......
                    #..#..#
                    .......
                    .......
                    #..#..#""",
            """
                    ..#....
                    ....#..
                    .#....#
                    ...#...
                    #....#.
                    ..#....
                    ....#..""",

            // 196 (2)
            """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######"""
    );

    private static boolean isInGridAtXY(String[] grid, int x, int y, char search) {
        return grid[x].charAt(y) == search;
    }

    private static boolean isSquare(
            String[] grid, int x, int y, int padding
    ) {
        return isInGridAtXY(grid, x + padding, y, '#')
                && isInGridAtXY(grid, x, y + padding, '#')
                && isInGridAtXY(grid, x + padding, y + padding, '#');
    }

    private static void partOne(String input) {
        int totalSquare = 0;
        final var grid = input.split("\n");

        final int rowsSize = grid.length;
        final int columnsSize = grid[0].length();
        for (int currentX = 0; currentX < rowsSize - 1; currentX++) {
            for (int currentY = 0; currentY < columnsSize - 1; currentY++) {
                if (isInGridAtXY(grid, currentX, currentY, '.')) {
                    continue;
                }

                int padding = 1;
                while (currentX + padding < rowsSize && currentY + padding < columnsSize) {
                    if (isSquare(grid, currentX, currentY, padding)) {
                        totalSquare++;
                    }
                    padding++;
                }

            }
        }
        IO.println(input + "\nTotal: " + totalSquare + "\n");

    }

    private static boolean isSquareWithRotation(
            String[] grid, int x, int y, int padding, int rotation
    ) {
        return
                isInGridAtXY(grid, x, y + rotation, '#')
                        && isInGridAtXY(grid, x + padding - rotation, y, '#')
                        && isInGridAtXY(grid, x + rotation, y + padding, '#')
                        && isInGridAtXY(grid, x + padding, y + padding - rotation, '#');
    }


    private static void partTwo(String input) {
        int totalSquare = 0;
        final var grid = input.split("\n");

        final int rowsSize = grid.length;
        final int columnsSize = grid[0].length();

        for (int currentX = 0; currentX < rowsSize - 1; currentX++) {
            for (int currentY = 0; currentY < columnsSize - 1; currentY++) {
                int padding = 1;

                while (currentX + padding < rowsSize && currentY + padding < columnsSize) {
                    for (int rotation = 0; rotation < padding; rotation++) {

                        if (isSquareWithRotation(grid, currentX, currentY, padding, rotation)) {
                            totalSquare++;
                        }

                    }

                    padding++;
                }

            }
        }
        IO.println(input + "\nTotal: " + totalSquare + "\n");

    }


    public static void main() {
        IO.println("Part 1");
        for (var input : inputs) {
            partOne(input);
        }

        IO.println("Part 2");
        for (var input : inputs2) {
            partTwo(input);
        }
    }

}
