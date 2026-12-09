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
            System.out.println("Result: "import java.util.*;

public class GradeCalculator {

    /*scanner is declared outside the main method so that
    every method in this class can use it.*/
    static Scanner scanner = new Scanner(System.in); 
    public static void main(String[] args){
        System.out.println ("SIMPLE GRADE CALCULATOR");
        boolean running = true;

        while (running) { //loop to keep the program running until user chooses to exit
            printMenu();
            int choice = readMenuChoice();

            if (choice == 5) {
                running = false;
                System.out.println("Goodbye! ");
            }
            else {
                double a = readNumber ("Enter the first number: ");
                double b = readNumber ("Enter the second number: ");
                calculate (choice, a, b);
            }
        }
        scanner.close();
        
    }

    //new method- showing the menu
    static void printMenu() {
        System.out.println();
         System.out.println("1. Add.");
        System.out.println("2. Subtract.");
        System.out.println("3. Multiply.");
        System.out.println("4. Divide.");
        System.out.println("5. Exit. ");
        
    }

    //new method- menu choice
    static int readMenuChoice() {
        while (true) {
        System.out.print("Select an operation you wish to use (From 1 - 5): ");
        String text = scanner.nextLine(). trim(); //reads whole line as text and removes spaces from both ends
        try {
            int choice = Integer.parseInt(text); //converts text into an int
            if (choice >= 1 && choice <= 5) { //&& means 'and'; range check (both must be true)
                return choice; //ives valid number to caller and ends the method and loop
            }

            System.out.println("Oops! Please choose a number from 1 to 5. ");
        }
        catch (NumberFormatException e) { //if code throws an exception, will jump to catch instead of crashing
            System.out.println("That is not a whole number. Try again. ");
        }
        }
    }

    //new method- safe decimal number
    static double readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            try {
                return Double.parseDouble(text); //converts text into double variable
            }
            catch (NumberFormatException e) {
                System.out.println("Oops! That is not a valid number. Try again. ");
            }
        }
    }

    //new method- doing the maths and showing the result
    static void calculate(int choice, double a, double b) {
        if (choice == 4 && b == 0) { //check divide by zero first (guard clause)
            System.out.println("Oops! Error: you cannot divide by zero. ");
            return;
        }

        double result = 0;
        String symbol = ""; //remembers which symbol to show in the output

        switch (choice) {
            case 1:
                result = add (a , b);
                symbol = "+";
                break;

            case 2:
                result = subtract (a , b);
                symbol = "-";
                break;

            case 3:
                result = multiply (a , b );
                symbol = "*";
                break;

            case 4:
                result = divide (a , b);
                symbol = "/";
                break;
        }
        /*formatted output. %.2f is a decimal with 2 digits after the point; 
        %s is the text; %n is the new line. Eah placeholder is filled by the 
        next value in order*/
        System.out.printf ("%.2f %s %.2f = %.2f%n" , a, symbol, b, result);
    }

    //four methods of calculation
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


} + multiply(a , b));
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
