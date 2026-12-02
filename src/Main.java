import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {

    public static void main(String[] args) {

        System.out.println("Vaarags");

        System.out.println(sum(1, 2,3, 4));

        // 2d Arrays

        String[][] fruits = {{"Apple", "Mango", "Banana", "Chikoo", "Grapes", "Dryfruit"}};

        String[][] cricketers = {{"Sachin", "Sehwag", "Dravid"},
                                  { "Ganguly" , "Dhoni", "Kohli"}};

        for(String[] rows: fruits){
            System.out.println(rows.length);
            for(String fruit: rows){
                System.out.print(fruit + " ");
            }
            System.out.println();
        }

        for(String[] rows: cricketers){
            System.out.println(rows.length);
            for(String players: rows){
                System.out.print(players + " ");
            }
            System.out.println();
        }

    }

    static int sum(int...numbers){
        int sum = 0;
        for(int no: numbers){
            sum += no;
        }
        return sum;
    }




}
