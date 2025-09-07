import java.util.Random;

public class DataFactory {

    private static Random random = new Random();

    public static String generateRandomNumbers(int capacity) {
        StringBuilder numbers = new StringBuilder(capacity);

        for (int i = 0; i < 4; i++) {
            numbers.append(random.nextInt(10));
        }

        return numbers.toString();
    }
}