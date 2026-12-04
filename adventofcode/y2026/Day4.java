package y2026;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
// import java.util.Comparator;
import java.util.List;
import java.util.Map;
// import java.util.stream.Collector;
import java.util.stream.Collectors;
// import java.util.Arrays;
// import java.util.Map;
// import java.util.stream.*;
// import java.util.function.Function;
// import java.util.HashMap;

/**
 * https://adventofcode.com/2026/day/4
 */
public class Day4 {

    /** The class being run, looked up at runtime so a copy's day and input folder follow its own name and package. */
    static final Class<?> SELF = MethodHandles.lookup().lookupClass();

    /** The day number, taken from the digits in the class name. */
    static final int DAY = Integer.parseInt(SELF.getSimpleName().replaceAll("\\D", ""));

    /** Expected answers as { star 1, star 2 }; {@code null} means not known yet. {@code N_test.txt} uses "test", {@code N_test_1.txt} uses "test_1", and {@code N.txt} uses "actual". */
    static final Map<String, Object[]> ANSWERS = Map.of(
        "test", new Object[] { 16+4+2, 46 },
        "test_p2", new Object[] { 31, 16 },
        "actual", new Object[] { 7973, 1919 } // 215 < x
    );

    /** Never instantiated; every member is static. */
    private Day4() {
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

    static String[] getParts(String barcode, int splitsize) {
        // Fix the length so splits are even
        String padded = barcode + "?".repeat((splitsize - barcode.length() % splitsize) % splitsize);
        // split into parts
        return padded.split("(?<=\\G.{" + splitsize + "})");
    }

    static int findCost(String barcode) {
        debug("===========" + " " + barcode);
        // debug(barcode);

        // For each size slice, starting smallest, is it a pattern?
        sizes: for (int splitsize = 1; splitsize < barcode.length(); splitsize++) {
            String[] parts = getParts(barcode, splitsize);

            // debug(Arrays.toString(parts));

            String pattern = parts[0];
            // For each hunk starting at 1 using zero as the base
            for (int id_part = 1; id_part < parts.length; id_part++) {
                String newPattern = "";

                // For each char set in each hunk
                for (int i = 0; i < pattern.length(); i++) {
                    char pChar = pattern.charAt(i);
                    char cChar = parts[id_part].charAt(i);

                    if (pChar == cChar || pChar == '?') {
                        newPattern += cChar;
                    } else if (cChar == '?') {
                        newPattern += pChar;
                    } else {
                        continue sizes;
                    }
                } // end char comparison

                pattern = newPattern;
            } // end checking of hunks

            debug(barcode + " -> " + pattern + " == " + pattern.length());
            return pattern.length();
            
        } // end splitting barcodes

        debug(barcode + " -> " + barcode + " == " + barcode.length());
        return barcode.length();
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
        List<String> rawBarcodes = rawData.stream()
                .map(String::strip)
                // .map(line -> Arrays.stream(line.split(" "))
                //     .toList())
                .toList();
        String rawBarcode = rawBarcodes.stream()
                .collect(Collectors.joining());
                
        // debug(rawBarcode);

        // String CODES = "roygbv";

        int cost1 = 0;
        // For each barcode
        for (String barcode : rawBarcodes) {
            cost1 += findCost(barcode);
        } // end all barcodes

        int cost2 = findCost(rawBarcode);

        testStar(file, 1, cost1);
        testStar(file, 2, cost2);
    }

    /**
     * Runs the example input, and the real input once its line is uncommented.
     *
     * @param args not used
     * @throws IOException if an input file cannot be read
     */
    public static void main(String[] args) throws IOException {
        code(DAY + "_test.txt");
        code(DAY + "_test_p2.txt");
        code(DAY + ".txt");
    }
}
