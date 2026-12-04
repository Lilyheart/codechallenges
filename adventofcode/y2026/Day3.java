package y2026;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
// import java.util.Comparator;
import java.util.List;
import java.util.Arrays;
import java.util.Map;
// import java.util.stream.*;
// import java.util.function.Function;

/**
 * https://adventofcode.com/2026/day/3
 */
public class Day3 {

    /** The class being run, looked up at runtime so a copy's day and input folder follow its own name and package. */
    static final Class<?> SELF = MethodHandles.lookup().lookupClass();

    /** The day number, taken from the digits in the class name. */
    static final int DAY = Integer.parseInt(SELF.getSimpleName().replaceAll("\\D", ""));

    /** Expected answers as { star 1, star 2 }; {@code null} means not known yet. {@code N_test.txt} uses "test", {@code N_test_1.txt} uses "test_1", and {@code N.txt} uses "actual". */
    static final Map<String, Object[]> ANSWERS = Map.of(
        "test_1", new Object[] { 1, 1 },
        "test_1_1", new Object[] { 0, 1 },
        "test_2", new Object[] { 2, 4 },
        "test_3", new Object[] { 5, 6 },
        "test_4", new Object[] { 91, 196 },
        "actual", new Object[] { 314, 1596 }
    );

    /** Never instantiated; every member is static. */
    private Day3() {
    }

    /**
     * Prints a value while working out a solution. Comment out the print to silence every call at once.
     *
     * @param o the value to print
     */
    static void debug(Object o) {
        System.out.println(o);
    }

    /**
     * Prints a star's answer beside its expected answer: 🎄🎄🎄 when they match, ❌ when they don't, ❔ when the expected answer is {@code null}.
     *
     * @param file the input file name, which picks the entry in {@link #ANSWERS}
     * @param star 1 or 2
     * @param answer the computed answer
     */
    static void testStar(String file, int star, Object answer) {
        String key = file.contains("test") ? file.substring(file.indexOf("test"), file.indexOf(".")) : "actual";
        Object correctAnswer = ANSWERS.get(key)[star - 1];
        if (correctAnswer == null) {
            System.out.printf("Star %d = %s (unknown answer) ❔%n", star, answer);
        } else {
            // Compared as text so 357, 357L and "357" all match.
            boolean correct = String.valueOf(answer).equals(String.valueOf(correctAnswer));
            System.out.printf("Star %d = %s (should be %s) %s%n", star, answer, correctAnswer, correct ? "🎄🎄🎄" : "❌");
        }
    }

    static Boolean isCorner(List<List<String>> input, int row, int col) {
        return input.get(row).get(col).equals("#");
    }

    static final int ID_ROW = 0;
    static final int ID_COL = 1;
    

    /**
     * Reads one input file, solves the puzzle for it, and checks each star's answer.
     *
     * @param file the file name inside this year's {@code input} folder, such as {@code 3_test.txt}
     * @throws IOException if the input file cannot be read
     */
    static void code(String file) throws IOException {

        System.out.println("===== " + file + " =====");

        // VS Code runs from the repo root, and the package name is the year folder.
        Path input = Path.of("adventofcode", SELF.getPackageName(), "input", file);
        // grid is a list of each row and each row is a list of space separated strings
        List<String> rawData = Files.readAllLines(input);
        List<List<String>> grid = rawData.stream()
                .map(String::strip)
                .map(line -> Arrays.stream(line.split(""))
                    .toList())
                .toList();
                
        // debug(grid);

        int squares = 0;
        int diamonds = 0;

        // Row of pivot
        for (int row = 0; row < grid.size()-1; row++) {
            for (int col = 0; col < grid.get(row).size()-1; col++) {
                for (int offset1 = 1; offset1 <= grid.size()-col-1; offset1++) {
                    for (int offset2 = 0; offset2 <= col && row+offset1+offset2 < grid.size(); offset2++) {
                        if (isCorner(grid, row,                 col) &&
                            isCorner(grid, row+offset1,         col-offset2) &&
                            isCorner(grid, row+offset2,         col+offset1) &&
                            isCorner(grid, row+offset1+offset2, col+offset1-offset2)) {
                                if (offset2 == 0) squares++;
                                diamonds++;
                            }
                    } // end pivot
                } // end box
            } // end col
        } // end row

        testStar(file, 1, squares);
        testStar(file, 2, diamonds);
    }

    /**
     * Runs the example input, and the real input once its line is uncommented.
     *
     * @param args not used
     * @throws IOException if an input file cannot be read
     */
    public static void main(String[] args) throws IOException {
        code(DAY + "_test_1.txt");
        code(DAY + "_test_1_1.txt");
        code(DAY + "_test_2.txt");
        code(DAY + "_test_3.txt");
        code(DAY + "_test_4.txt");
        code(DAY + ".txt");
    }
}
