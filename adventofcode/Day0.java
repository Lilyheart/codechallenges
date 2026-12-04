import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
// import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
// import java.util.Map;
// import java.util.stream.*;
// import java.util.function.Function;

/**
 * Starter code for one Advent of Code day. A copy named {@code DayN} in package {@code yYYYY} reads its input from {@code adventofcode/yYYYY/input/}. "Helper methods" are copied into each day and intentionally are not in a helper class as they are actually starter code and can be modified to fit each day's need. 
 * 
 * This starter code is a ClaudeAI rewrite of my handcoded day_0.py python code.
 */
public class Day0 {

    /** The class being run, looked up at runtime so a copy's day and input folder follow its own name and package. */
    static final Class<?> SELF = MethodHandles.lookup().lookupClass();

    /** The day number, taken from the digits in the class name. */
    static final int DAY = Integer.parseInt(SELF.getSimpleName().replaceAll("\\D", ""));

    /** Expected answers as { star 1, star 2 }; {@code null} means not known yet. {@code N_test.txt} uses "test", {@code N_test_1.txt} uses "test_1", and {@code N.txt} uses "actual". */
    static final Map<String, Object[]> ANSWERS = Map.of(
        "test", new Object[] { null, null },
        "actual", new Object[] { null, null }
    );

    /** Never instantiated; every member is static. */
    private Day0() {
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
        List<List<String>> splitRawData = rawData.stream()
                .map(String::strip)
                .map(line -> Arrays.stream(line.split(" "))
                    .toList())
                .toList();
                
        debug(splitRawData);

        testStar(file, 1, null);
        // testStar(file, 2, null);
    }

    /**
     * Runs the example input, and the real input once its line is uncommented.
     *
     * @param args not used
     * @throws IOException if an input file cannot be read
     */
    public static void main(String[] args) throws IOException {
        code(DAY + "_test.txt");
        // code(DAY + ".txt");
    }
}
