package B_ClassAndObject.BuildInClasses;


import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

public class BuiltInClasses {

    public static void main(String[] args) {

        // ====================================================
        // String Class
        // ====================================================

        String name = "Asif";

        System.out.println("Length : " + name.length());
        System.out.println("Uppercase : " + name.toUpperCase());

        // ====================================================
        // Math Class
        // ====================================================

        System.out.println("Square Root : " + Math.sqrt(25));
        System.out.println("Maximum : " + Math.max(10, 20));

        // ====================================================
        // System Class
        // ====================================================

        System.out.println("Learning OOP");

        // ====================================================
        // File Class
        // ====================================================

        File file = new File("data.txt");

        System.out.println("File Name : " + file.getName());
        System.out.println("File Exists : " + file.exists());

        // ====================================================
        // Date and Time Classes
        // ====================================================

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Date : " + date);
        System.out.println("Time : " + time);
        System.out.println("Date & Time : " + dateTime);

        // ====================================================
        // Scanner Class
        // ====================================================

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Name : ");
        String userName = sc.nextLine();

        System.out.println("Welcome " + userName);

        // ====================================================
        // Random Class
        // ====================================================

        Random random = new Random();

        int randomNumber = random.nextInt(100);

        System.out.println("Random Number : " + randomNumber);

        // ====================================================
        // Wrapper Classes
        // ====================================================

        Integer num = 100;
        Double price = 99.99;
        Character grade = 'A';
        Boolean status = true;

        System.out.println("Integer : " + num);
        System.out.println("Double : " + price);
        System.out.println("Character : " + grade);
        System.out.println("Boolean : " + status);

        sc.close();
    }
}