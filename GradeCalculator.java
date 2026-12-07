import java.util.*;

public class GradeCalculator {

    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.println ("===== SIMPLE GRADE CALCULATOR =====");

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
        int choice = scanner.nextInt(); //int is use as it is perfect for option selections (whole numbers)
        
        double result =0;
        /*if-else is suitable for complex but flexible conditions; and switch case 
        when checking multipe possible values for a single variable (think of as one big menu)*/
        switch (choice) {
            case 1: //depending on the choice made by user; case=choice number
                result = a + b;
                break; //a clasic bug- breaking stops and exits switch

            case 2:
                result = a - b;
                break;

            case 3:
                result = a * b;
                break;

            case 4:
                if (b == 0) {
                    System.out.println ("Oops! Error: you cannot divide by zero! ");
                    scanner.close();
                    return;
                }

                result = a / b;
                break;

            default: //runs if no case is match -almost like a final 'else'.
                System.out.println("Invalid choice. Please pick from 1-4.");
            scanner.close();
            return;
        }
        
         System.out.println("Result: " + result);
        scanner.close();
            
        }

       
        
       

        
    }
