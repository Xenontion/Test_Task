import java.math.BigInteger;

public class Task3 {
    public static void main(String[] args) {
        // Calculate 100! using BigInteger because the result exceeds primitive types.
        BigInteger factorial = BigInteger.ONE;

        for (int i = 2; i <= 100; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        // Add all digits of the factorial result.
        int digitSum = 0;
        for (char digit : factorial.toString().toCharArray()) {
            digitSum += Character.getNumericValue(digit);
        }

        System.out.println(digitSum);
    }
}
