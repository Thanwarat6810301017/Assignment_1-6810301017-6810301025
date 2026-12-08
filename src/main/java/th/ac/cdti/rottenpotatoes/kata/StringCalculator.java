package th.ac.cdti.rottenpotatoes.kata;
import java.util.ArrayList;
import java.util.List;
/**
 * String calculator kata: sums the numbers in a string separated by commas or newlines.
 */
public final class StringCalculator {

    private StringCalculator() {
    }

    /**
     * Returns 0 for the empty string.
     */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        String[] items = numbers.split("[,\\n]");
        List<String> invalidItems = new ArrayList<>();
        int total = 0;

        for (String item : items) {
            int value = Integer.parseInt(item);
            if (value < 0) {
                invalidItems.add(String.valueOf(value));
            }
            total += value;
        }

        if (!invalidItems.isEmpty()) {
            throw new IllegalArgumentException("negatives not allowed: " + String.join(", ", invalidItems));
        }
        return total;
    }

}