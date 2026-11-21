import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {

    public static void main (String[] args){

       boolean isStudent = true;
       boolean ischemistryStudent = true;
       double value = 0.0007;

       if(isStudent){
           System.out.println("Yes he is student");
           if(ischemistryStudent){
               System.out.println("Yes he is chemistry student");
           }
       }else {
           System.out.println("he is not a student");
       }

        System.out.printf("The value is %.3f", value);

       //String Methods
        String name = "Nikhil";

        int length = name.length();
        char letter = name.charAt(0);

        System.out.println("\n" + letter);

        int lastIndex = name.lastIndexOf("l");
        System.out.println(lastIndex);

        name = name.toUpperCase();
        System.out.println(name);

        name = name.toLowerCase();

        if(name.contains(" ")){
            System.out.println("Your name contains no space");
        }else{
            System.out.println("Your name does not contain any spaces");
        }

        //Substrings - A method use to extract a portion of a string

        String email = "nikhilgharge93@gmail.com";
        String username = email.substring(0, 6);

        String domain = email.substring(15, 24);
        System.out.println(domain);

        // weight * 0.453592 ( lbs to weights )

        // weight * 2.20462

        double weightLbs;
        double weightKgs;


        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your weight in lbs : ");

        weightLbs = scanner.nextDouble();

        System.out.printf("The user weight is %.3f in lbs", weightLbs);

        System.out.println("\n " + "The weight for user " + (weightLbs * .453592));

        System.out.println("Enter your weight in kgs :");

        weightKgs = scanner.nextDouble();

        System.out.println("The user weight is in kgs" + weightKgs);

        System.out.printf("\n" + "The weight for user in %.3f lbs ", (weightLbs * 2.20462));


        // ternary operator

        int score = 75;

        String distinction = score >= 75 ? "Distinction" : "Second class";

        System.out.println("The user scoreboard is " + distinction);

        // Temp conversion program

        double temp;
        double newTemp;
        String unit;

        System.out.println("Enter the temp : ");
        temp = scanner.nextDouble();

        System.out.println("Ask the user if he wants to convert in C or F");
        unit = scanner.next().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 5 / 9) + 32;

        System.out.printf("%.1f%s", newTemp, unit);





    }
}
