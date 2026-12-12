public class Third {

    // Check password length
    static boolean isValid(String password) {
        return password.length() >= 8;
    }

    // Overloaded method
    static boolean isValid(String password, int minLength) {
        return password.length() >= minLength;
    }

    // Count digits in password
    static int countDigits(String password) {

        int count = 0;

        for (int i = 0; i < password.length(); i++) {

            char c = password.charAt(i);

            if (Character.isDigit(c)) {
                count++;
            }
        }

        return count;
    }

    // Recursive factorial
    static int factorial(int n) {

        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // Find maximum number
    static int findMax(int[] numbers) {

        int max = numbers[0];

        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        String password = "Ahmed12345";

        System.out.println("Valid: " + isValid(password));
        System.out.println("Custom validation: "
                + isValid(password, 12));

        System.out.println("Digits: " + countDigits(password));

        int[] numbers = {10, 50, 20, 90, 30};

        System.out.println("Maximum: " + findMax(numbers));

        int number = 5;

        System.out.println("Factorial: " + factorial(number));
    }
}
