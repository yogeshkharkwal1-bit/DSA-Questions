public class Logic {

    // Factorial of n (returns long to support larger values up to 20!)
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }

        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Sum of first n natural numbers (1 + 2 + ... + n)
    public static long sumOfAll(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative.");
        }

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    // Binary to Decimal (e.g., 1011 -> 11)
    public static int binaryToDecimal(int binaryNum) {
        if (binaryNum < 0) {
            throw new IllegalArgumentException("Binary input must be non-negative.");
        }

        int n = binaryNum;
        int decimal = 0;
        int powerOfTwo = 1;

        while (n > 0) {
            int lastDigit = n % 10;
            if (lastDigit != 0 && lastDigit != 1) {
                throw new IllegalArgumentException("Invalid binary digit found: " + lastDigit);
            }
            decimal += lastDigit * powerOfTwo;
            powerOfTwo *= 2;
            n /= 10;
        }

        return decimal;
    }

    // Decimal to Binary (uses StringBuilder to avoid int overflow)
    public static String decimalToBinary(int decimalNum) {
        if (decimalNum < 0) {
            throw new IllegalArgumentException("Decimal input must be non-negative.");
        }
        if (decimalNum == 0) {
            return "0";
        }

        StringBuilder binary = new StringBuilder();
        int n = decimalNum;

        while (n > 0) {
            int remainder = n % 2;
            binary.append(remainder);
            n /= 2;
        }

        return binary.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println("Factorial(5): " + factorial(5));
        System.out.println("Sum(1..5): " + sumOfAll(5));
        System.out.println("Binary 1011 -> Decimal: " + binaryToDecimal(1011));
        System.out.println("Decimal 13 -> Binary: " + decimalToBinary(13));
    }
}