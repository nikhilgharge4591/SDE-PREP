import java.util.Scanner;


public class Main {

    public static void main (String[] args){

        // This is my First Java Program.

        /*
          Multi Line Payment
         */
        System.out.println("Hello, I am Nikhil Gharge");
        System.out.println("I like Pizza , its really good");

        //Variable = Resuable container for a value

        // Primitive = Simple value stored directly in memory ( stack )
        // Reference = Memory address ( stack ) that points to the ( heap )

        int firstNumber = 10;
        int secondNumber = 20;

        System.out.println(firstNumber + secondNumber);

        double decimalNumber = 30.5;

        System.out.println("The decimal number is " + decimalNumber);

        double temperature = 19.7;

        System.out.println("The temperature outside is " + temperature);

        boolean isStudent = true;

        System.out.println("He is " + isStudent);

        boolean forSale = true;

        System.out.println("it is " + forSale);

        if( isStudent){
            System.out.println("You are student");
        }else{
            System.out.println("You are not student");
        }

        // Reference

        //Array

        String name = "Nikhil Gharge";
        System.out.println(name);

        String email  = "nikhilgharge93@gamil.com";
        System.out.println(email);

        char currency = '$';


        //Scanner

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name :");
        String result = scanner.nextLine();

        System.out.println("Enter your age : ");
        int age = scanner.nextInt();


        System.out.println("Enter your gpa: ");
        double gpa = scanner.nextDouble();

        System.out.println("Hello " + result + " and age is : " + age + "and gpa is " + gpa);

        scanner.close();

    }
}
