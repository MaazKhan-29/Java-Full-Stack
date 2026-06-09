package C_controlflow;


public class A_DecisionMaking {

    public static void main(String[] args) {

        // Example 1 : if Statement
        int age = 20;

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        }

        // Example 2 : if-else Statement
        int marks = 35;

        if (marks >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // Example 3 : else-if Ladder
        int score = 85;

        if (score >= 90) {
            System.out.println("Grade A");
        } else if (score >= 75) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }

        // Example 4 : Nested if
        boolean usernameCorrect = true;
        boolean passwordCorrect = true;

        if (usernameCorrect) {
            if (passwordCorrect) {
                System.out.println("Login Successful");
            }
        }

        // Example 5 : switch Statement
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            default:
                System.out.println("Invalid Day");
        }

        // Another Form of Switch case (Arrow Syntax)

        int Day = 2;

        switch(Day) {

            case 1 -> System.out.println("Monday");

            case 2 -> System.out.println("Tuesday");

            case 3 -> System.out.println("Wednesday");

            default -> System.out.println("Invalid Day");
        }

        // Another Form of Switch case (new to ver 25)

        char grade = 'A';

        System.out.println(
                switch (grade) {

                    case 'A' -> "Excellent";

                    case 'B' -> "Very Good";

                    case 'C' -> "Good";

                    case 'D' -> "Average";

                    case 'F' -> "Fail";

                    default -> "Invalid Grade";
                }
        );
    }
}