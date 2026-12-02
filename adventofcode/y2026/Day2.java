package y2026;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
// import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.*;
// import java.util.function.Function;

/**
 * https://adventofcode.com/2026/day/2
 */
public class Day2 {

    /** The class being run, looked up at runtime so a copy's day and input folder follow its own name and package. */
    static final Class<?> SELF = MethodHandles.lookup().lookupClass();

    /** The day number, taken from the digits in the class name. */
    static final int DAY = Integer.parseInt(SELF.getSimpleName().replaceAll("\\D", ""));

    /** Expected answers for the example input as { star 1, star 2 }; {@code null} means not known yet. */
    static final Object[] TEST = { 16, 32 };

    /** Expected answers for the real input as { star 1, star 2 }; {@code null} means not known yet. */
    static final Object[] ACTUAL = { 3840, null };

    /** Never instantiated; every member is static. */
    private Day2() {
    }

    /**
     * Prints a value while working out a solution. Comment out the print to silence every call at once.
     *
     * @param o the value to print
     */
    static void debug(Object o) {
        // System.out.println(o);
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

    final static String WPSERIES = "roygbv";

    static int distance(String start, String goal) {
        int diff = WPSERIES.indexOf(start) - WPSERIES.indexOf(goal);
        return Math.floorMod(diff - 1, 6) + 1;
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
        // splitRawData is a list of each row and each row is a list of space separated strings
        List<String> rawData = Files.readAllLines(input);
        String[] instructions = rawData.stream()
                .map(String::strip)
                .collect(Collectors.joining())
                .split("");
                
        // debug(splitRawData);

        final String WPSERIES = "roygbv";
        record Pair(String start, String end) {};
        Map<Pair, Integer> distances = new HashMap<>();

        for (String strStart : WPSERIES.split("")) {
            for (String strGoal : WPSERIES.split("")) {
                int indxAt = WPSERIES.indexOf(strStart);
                int indxGoal = WPSERIES.indexOf(strGoal);

                int dist = 0;
                if (indxAt < indxGoal) {
                    dist = indxGoal - indxAt;
                } else {
                    dist = 6 + indxGoal - indxAt;
                }

                distances.put(new Pair(strStart, strGoal), dist);
            }
        }

        int counter1 = 0;
        for (int i = 0; i < instructions.length; i++) {

            String strGoal = instructions[i];
            String strAt = WPSERIES.split("")[counter1 % WPSERIES.length()];

            counter1 += distances.get(new Pair(strAt, strGoal));
        }

        List<String> remInstructions = new ArrayList<>(Arrays.asList(instructions));

        int counter2 = 0;
        while(remInstructions.size() > 0) {
            debug(remInstructions);
            String strAt = WPSERIES.split("")[counter2 % WPSERIES.length()];
            
            int maxDist = 0;
            String maxNode = "";

            for (String potenGoal : remInstructions) {
                int dist = distances.get(new Pair(strAt, potenGoal));
                if (dist > maxDist) {
                    maxDist = dist;
                    maxNode = potenGoal;
                }
            }

            counter2 += maxDist;
            remInstructions.remove(maxNode);
        }

        testStar(file, 1, counter1);
        testStar(file, 2, counter2);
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
