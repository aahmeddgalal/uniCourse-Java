public class First {
    public static void main(String[] args) {

        String name = "Ahmed";
        int id = 1025;

        double math = 85.5;
        double physics = 90;
        double programming = 95;
        // this should have been something
        double total = math + physics + programming;
        double average = total / 3;

        boolean passed = average >= 50;

        System.out.println("===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);

        if (average >= 90) {
            System.out.println("Grade: A");
        } else if (average >= 80) {
            System.out.println("Grade: B");
        } else if (average >= 70) {
            System.out.println("Grade: C");
        } else if (passed) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Failed!");
        }

        int choice = 2;

        switch (choice) {
            case 1:
                System.out.println("Show student details");
                break;
            case 2:
                System.out.println("Show academic results");
                break;
            default:
                System.out.println("Invalid choice");
        }

        System.out.println("Rounded average: " + Math.round(average));
    }
}
