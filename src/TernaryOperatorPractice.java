public class TernaryOperatorPractice {
    public static void main(String[] args) {
        System.out.println("=== TERNARY OPERATOR EXERCISES ===\n");

        int age = 20;
        String ageStatus = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Age status: " + ageStatus);

        int number = -5;
        String numberSign = (number > 0) ? "Positive" : "Non-positive";
        System.out.println("Number sign: " + numberSign);

        int score = 85;
        String result = (score >= 70) ? "Pass" : "Fail";
        System.out.println("Result: " + result);

        double temperature = 22.5;
        String tempDesc = (temperature > 25) ? "Hot" : "Cool";
        System.out.println("Temperature: " + tempDesc);

        int num = 15;
        String evenOdd = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println("Number is: " + evenOdd);

        double purchaseAmount = 150.0;
        double discount = (purchaseAmount >= 100) ? 10 : 0;
        System.out.println("Discount: $" + discount);

        String text = "Hello World";
        String lengthStatus = (text.length() > 5) ? "Long" : "Short";
        System.out.println("String length: " + lengthStatus);

        int a = 25;
        int b = 30;
        int maximum = (a > b) ? a : b;
        System.out.println("Maximum: " + maximum);

        int value = -42;
        int absoluteValue = (value >= 0) ? value : -value;
        System.out.println("Absolute value: " + absoluteValue);

        int examScore = 88;
        String grade = (examScore >= 90) ? "A" : (examScore >= 80) ? "B" : "C";
        System.out.println("Grade: " + grade);

        boolean isActive = true;
        String activeStatus = (isActive) ? "Yes" : "No";
        System.out.println("Active: " + activeStatus);

        int x = 15, y = 8, z = 12;
        int minimum = (x < y) ? (x < z ? x : z) : (y < z ? y : z);
        System.out.println("Minimum: " + minimum);
    }
}

