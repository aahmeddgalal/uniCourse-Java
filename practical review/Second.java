public class Second {

    static String[] books = {
        "Java",
        "Clean Code",
        "Algorithms",
        "Mathematics",
        "Physics"
    };

    static double[] prices = {200, 350, 400, 150, 180};

    static void showBooks() {

        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " +
                    books[i] + " - " + prices[i]);
        }
    }

    static void searchBook(String name) {

        boolean found = false;

        for (String book : books) {

            if (book.equalsIgnoreCase(name)) {
                System.out.println("Book found: " + book);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    static double calculateTotal() {

        double total = 0;

        for (double price : prices) {

            if (price <= 0) {
                continue;
            }

            total += price;
        }

        return total;
    }

    public static void main(String[] args) {

        int option = 1;
        int counter = 0;

        while (counter < 2) {

            switch (option) {

                case 1:
                    showBooks();
                    break;

                case 2:
                    searchBook("Java");
                    break;

                default:
                    System.out.println("Invalid option");
            }

            counter++;
            option++;
        }

        searchBook("Clean Code");

        System.out.println("Total: " + calculateTotal());
    }
}
