import java.util.*;

public class GradeCalculator {

    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.println ("SIMPLE GRADE CALCULATOR");

        /*double is used instead of float because it is more accurate
        Java's built-in default for decimals, and requires less extra code to use*/
        System.out.print("Enter the first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double b = scanner.nextDouble();

        System.out.println("1. Add.");
        System.out.println("2. Subtract.");
        System.out.println("3. Multiply.");
        System.out.println("4. Divide.");
        System.out.print("Select an operation you wish to use: ");
        int choice = scanner.nextInt(); //int is used as it is perfect for option selections (whole numbers)
        
        
        //using methods to calculate,starting with if/else
        if (choice == 1) {
            System.out.println("Result: " + add (a , b));
        } 
        else if (choice == 2) {
            System.out.println("Result: " + subtract (a , b)); 
        }
        else if (choice == 3) {
            System.out.println("Result: " + multiply(a , b));
        }
        else if (choice == 4) {
            if (b == 0) {
                System.out.println("OOps! Error: You cannot divide by zero. ");
            } else {
                System.out.println("Result: " + divide(a , b));
            }
        } else {
            System.out.println("Oops Invalid choice. Please select an operation from 1 to 4. ");
        }
            scanner.close();
        }

       
        //each method recieves two values and returns the answer.
        static double add(double x, double y) {
            return x + y;
        }
        static double subtract(double x, double y) {
            return x - y;
        }
        static double multiply(double x, double y) {
            return x * y;
        }
        static double divide (double x, double y) {
            return x / y;
        }
       

        
    }
