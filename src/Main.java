import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {

    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        // Switch

        String day = "Saturday";

        switch (day){
            case "Monday" -> System.out.println("Its a weekday");
            case "Tuesday" -> System.out.println("Its a weekday");
            case "Wednesday" -> System.out.println("Its a weekday");
            case "Thursday" -> System.out.println("Its a weekday");
            case "Friday" -> System.out.println("Its a weekday");
            case "Saturday" -> System.out.println("Its a weekend");
            case "Sunday" -> System.out.println("Its a weekend");
            default -> System.out.println("This will not happen");
        }

        String whichDay = scanner.nextLine();
        System.out.println("User entered the day is " + whichDay);
        switch (whichDay){
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("Its a weekday");
            case "Saturday", "Sunday" -> System.out.println("Its a weekend");
        }

        //Logical Operators

        double temp1 = 20.0;
        boolean isSunny = true;

        if(temp1 <=30 && temp1 >= 0){
            System.out.println("The Weather is good");
        }

        if( !isSunny){
            System.out.println("Not sunny ");
        }

        Scanner scanner1 = new Scanner(System.in);

        System.out.println("Enter the username");
        String userName = scanner1.nextLine();

        if(userName.length() < 4 || userName.length() > 12){
            System.out.println("Perfect , so the name is " + userName);
        }






    }
}
