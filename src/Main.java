import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {

    public static void main(String[] args) {

//        Scanner scanner = new Scanner(System.in);
//        // Switch
//
//        String day = "Saturday";
//
//        switch (day){
//            case "Monday" -> System.out.println("Its a weekday");
//            case "Tuesday" -> System.out.println("Its a weekday");
//            case "Wednesday" -> System.out.println("Its a weekday");
//            case "Thursday" -> System.out.println("Its a weekday");
//            case "Friday" -> System.out.println("Its a weekday");
//            case "Saturday" -> System.out.println("Its a weekend");
//            case "Sunday" -> System.out.println("Its a weekend");
//            default -> System.out.println("This will not happen");
//        }
//
//        String whichDay = scanner.nextLine();
//        System.out.println("User entered the day is " + whichDay);
//        switch (whichDay){
//            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("Its a weekday");
//            case "Saturday", "Sunday" -> System.out.println("Its a weekend");
//        }
//
//        //Logical Operators
//
//        double temp1 = 20.0;
//        boolean isSunny = true;
//
//        if(temp1 <=30 && temp1 >= 0){
//            System.out.println("The Weather is good");
//        }
//
//        if( !isSunny){
//            System.out.println("Not sunny ");
//        }
//
//        Scanner scanner1 = new Scanner(System.in);
//
//        System.out.println("Enter the username");
//        String userName = scanner1.nextLine();
//
//        if(userName.length() < 4 || userName.length() > 12){
//            System.out.println("Perfect , so the name is " + userName);
//        }

        //While Loops

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter the age");
//        String res = scanner.nextLine();
//
//        while (res == "Nikhil"){
//            System.out.println("Hey the name is correct");
//        }
//
//        System.out.println("Enter your age");
//        int age = scanner.nextInt();
//
//        while(age < 0){
//            System.out.println("Age cannot be negative");
//            age = scanner.nextInt();
//        }
//
//        System.out.println("Age is " + age);

        // Let's create Number Guessing Game

        // We have to enter no based on our guess and check if the user has entered the right no, he guessed it right

        int attempts = 0;
        boolean guess = false;

        System.out.println("This is Random Guess Game where the user has to enter the no and check if its correct");

        Random Random = new Random();

        Scanner scanner = new Scanner(System.in);

        int randomNo = Random.nextInt(1, 10);
        System.out.println(randomNo);


        while (guess == false) {
            System.out.println("Please enter the no");
            int userRes = scanner.nextInt();
            if (userRes == randomNo) {
                System.out.println("No guessed is right !!!");
                guess = true;
            } else {
                System.out.println("No guessed is wrong");
            }
        }

        attempts++;

        System.out.println("No of attempts " + attempts);

        // For Loops

        // Execute certain no of steps predefined types

        for (int i = 0; i <= 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }

        // break = break out of a loop ( STOP )

        // continue = skip current iteration of a loop ( SKIP )

        // Nested Loops

        // Task: Create a Project which will show matrix rows and columns.

        int rows;

        int columns;

        char symbol;

        System.out.println("Enter no of rows");
        rows = scanner.nextInt();

        System.out.println("Enter no of columns");
        columns = scanner.nextInt();

        System.out.println("Enter symbol");
        symbol = scanner.next().charAt(0);

        for (int i = 0; i < rows; i++) {
            System.out.println();
            for (int j = 0; j < columns; j++) {
                System.out.print(symbol);
            }
        }
        // Methods: Where we actually perform same functionality multiple times


        System.out.println(bakePizza("Brennans", "mozzarella"));

        String[] fruits = {"apple", "orange", "banana", "coconut"};

        for(String fruit:fruits)

        {
            System.out.println(fruit);
        }

        String[] names = new String[3];

        names[0] = "Nikhil";
        names[1] = "Laxman";
        names[2] = "Sandeep";

        for(String name : names){
            System.out.println(name);
        }


    }

    static String displayName() {
        return "Nikhil";
    }

    // overloaded methods = methods that share the same name , but different parameters  signature = name + parameters

    static String bakePizza(String bread) {
        return bread + "pizza";
    }

    static String bakePizza(String bread, String cheese) {
        return bread + "pizza";
    }



 }
