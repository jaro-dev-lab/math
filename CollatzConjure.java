import java.util.Scanner;
import java.util.Random;

public class CollatzConjure {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.print("Do you want to enter a number or generate a random one? n/r:");
    
        String input =sc.nextLine();

        while (!input.equals("n")  && !input.equals("r") ) {
            System.out.print("\"" +  input + "\" is not allowed, try again with n/r:");
            input = sc.nextLine();
        }

        int number;
    
        if (input.equals("n")) {
            System.out.print("Enter a number:");
            number = sc.nextInt();
            while (number < 1) {
                System.out.print("Number must be greater than 0, try again:");
                number = sc.nextInt();
            }
        } else {
            number = rd.nextInt(100000000) + 1;
        }

        sc.close();


        // Arithmetic part of the Collatz conjure

        do {
            if (number % 2 == 0) {
                number /= 2;
            } 
            else {
                number = 3 * number + 1;
            }
            System.out.print(number + " ");
        } while (number != 1);

        System.out.println();
        

    }
    
}
