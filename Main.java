import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of opening and closing parentheses.
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("N must be a non-negative integer.");
            return;
        }

        // The number of valid parentheses strings is the Catalan number C(n).
        System.out.println(countValidParentheses(n));
    }

    /**
     * Calculates the nth Catalan number using BigInteger.
     * The result can be too large for primitive integer types.
     */
    public static BigInteger countValidParentheses(int n) {
        BigInteger catalan = BigInteger.ONE;

        // C(0) = 1; for i >= 1: C(i) = C(i-1) * 2 * (2*i - 1) / (i + 1).
        for (int i = 1; i <= n; i++) {
            catalan = catalan
                    .multiply(BigInteger.valueOf(2L * (2L * i - 1L)))
                    .divide(BigInteger.valueOf(i + 1L));
        }

        return catalan;
    }
}