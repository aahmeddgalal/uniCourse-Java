public class Fourth {

    static String[] transactions = new String[10];
    static int transactionCount = 0;

    static double balance = 1000;

    // Deposit money
    static void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        balance += amount;

        saveTransaction("Deposit: " + amount);
    }

    // Withdraw money
    static void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal!");
            return;
        }

        balance -= amount;

        saveTransaction("Withdrawal: " + amount);
    }

    // Save transaction
    static void saveTransaction(String message) {

        if (transactionCount < transactions.length) {
            transactions[transactionCount] = message;
            transactionCount++;
        }
    }

    // Show transactions
    static void showTransactions() {

        for (int i = 0; i < transactionCount; i++) {

            if (transactions[i] == null) {
                continue;
            }

            System.out.println(transactions[i]);
        }
    }

    // Overloaded deposit method
    static void deposit(int amount) {
        deposit((double) amount);
    }

    // Calculate factorial
    static int factorial(int n) {

        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        int[] operations = {1, 2, 1, 3, 4};

        int i = 0;

        while (i < operations.length) {

            int choice = operations[i];

            switch (choice) {

                case 1:
                    deposit(500);
                    break;

                case 2:
                    withdraw(200);
                    break;

                case 3:
                    showTransactions();
                    break;

                case 4:
                    System.out.println("Balance: " + balance);
                    break;

                default:
                    System.out.println("Unknown operation");
                    break;
            }

            i++;
        }

        System.out.println("Final Balance: " + balance);

        System.out.println("Factorial of 5: " + factorial(5));
    }
}
