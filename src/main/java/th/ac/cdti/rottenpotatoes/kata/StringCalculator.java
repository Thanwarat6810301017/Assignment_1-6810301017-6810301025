package th.ac.cdti.rottenpotatoes.kata;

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
        int total = 0;
        for (String item : items) {
            total += Integer.parseInt(item);
        }
        return total;
    }

}