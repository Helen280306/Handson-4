public class IfStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== IF STATEMENT EXERCISES ===\n");

        int age = 20;
        if (age >= 18) {
            System.out.println("You are eligible to vote!");
        }

        String password = "mypassword123";
        if (password.length() >= 8) {
            System.out.println("Password is strong enough!");
        }

        char grade = 'A';
        if (grade == 'A') {
            System.out.println("Excellent grade!");
        }

        int number = 15;
        if (number > 0) {
            System.out.println("Number is positive!");

        }

        double temperature = 32.5;
        if (temperature > 30) {
            System.out.println("It's hot today!");
        }

        int[] numbers = {1, 2, 3, 4, 5};
        if (numbers.length > 3) {
            System.out.println("Array has sufficient elements!");
        }

        String name = "John";
        if (name.equals("John")) {
            System.out.println("Hello John!");
        }

        boolean isStudentActive = true;
        if (isStudentActive) {
            System.out.println("Student is active!");
        }

        int score = 85;
        if (score >= 80 && score <= 100) {
            System.out.println("High score achieved!");
        }

        double gpa = 3.7;
        int studentAge = 22;
        if (gpa >= 3.5 && studentAge <= 25) {
            System.out.println("Eligible for scholarship!");
        }
    }
}
