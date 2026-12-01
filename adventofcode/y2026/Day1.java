package y2026;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
// import java.util.Arrays;
import java.util.Map;
import java.util.stream.*;
import java.util.function.Function;

/**
 * https://adventofcode.com/2026/day/1
 */
public class Day1 {

    /** The class being run, looked up at runtime so a copy's day and input folder follow its own name and package. */
    static final Class<?> SELF = MethodHandles.lookup().lookupClass();

    /** The day number, taken from the digits in the class name. */
    static final int DAY = Integer.parseInt(SELF.getSimpleName().replaceAll("\\D", ""));

    /** Expected answers for the example input as { star 1, star 2 }; {@code null} means not known yet. */
    static final Object[] TEST = { 186276, 193050 };

    /** Expected answers for the real input as { star 1, star 2 }; {@code null} means not known yet. */
    static final Object[] ACTUAL = { 147517440, 333520242 };

    /** Never instantiated; every member is static. */
    private Day1() {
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
     * @param file the input file name; one containing "test" is checked against {@link #TEST}, any other against {@link #ACTUAL}
     * @param star 1 or 2
     * @param answer the computed answer
     */
    static void testStar(String file, int star, Object answer) {
        Object correctAnswer = (file.contains("test") ? TEST : ACTUAL)[star - 1];
        if (correctAnswer == null) {
            System.out.printf("Star %d = %s (unknown answer) ❔%n", star, answer);
        } else {
            // Compared as text so 357, 357L and "357" all match.
            boolean correct = String.valueOf(answer).equals(String.valueOf(correctAnswer));
            System.out.printf("Star %d = %s (should be %s) %s%n", star, answer, correctAnswer, correct ? "🎄🎄🎄" : "❌");
        }
    }

    /**\
     * Multiplies together the keys of the {@code limit} entries that sort first by value. With {@link Comparator#reverseOrder()} those are the most common keys; with {@link Comparator#naturalOrder()}, the least common.
     * 
     * @param counts a {@code Map<Integer, Long>} where the integer is the key to multiply by and the Long is the value to sort from
     * @param limit the number of items of the map to multiply by
     * @param comp the comparator used to sort the map before slicing.
     * @return the product of those keys
     */
    static int getProduct(Map<Integer, Long> counts, int limit, Comparator<Long> comp) {
        return counts
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(comp))
                .limit(limit)
                .map(Map.Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }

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
        List<String> rawData = Files.readAllLines(input);
        Map<Integer, Long> countedData = rawData.stream()
                .map(String::strip)
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        testStar(file, 1, getProduct(countedData, 3, Comparator.reverseOrder()));
        testStar(file, 2, getProduct(countedData, 3, Comparator.naturalOrder()));
    }

    /**
     * Runs the example input, and the real input once its line is uncommented.
     *
     * @param args not used
     * @throws IOException if an input file cannot be read
     */
    public static void main(String[] args) throws IOException {
        code(DAY + "_test.txt");
        code(DAY + ".txt");
    }
}
