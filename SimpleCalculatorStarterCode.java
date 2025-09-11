

// */ 
import java.util.*; 
public class SimpleCalculatorStarterCode{ 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  
        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Welcome " + name );
        System.out.print(" Enter the two number to your equation?");
        String number1 = input.nextLine();
        String number2 = input.nextLine();
        System.out.print(number1 + number2 );
        System.out.print("How would you like to solve these two numbers equation?(+, -, *, +)");
        String equation = input.nextLine();
        System.out.print( number1 + equation + number2 );

        /* 
            ✔️// User Input - User Input need a scanner 
            - Ask user the user for two numbers 

            // Operators - List??
            Need Addition 
            Need Suntration 
            Need Multiplication
            Need Division 

            // Add dialog 
            // confirm the equation that was seletction
            // Make sure the math is mathing (making sure it complies correctly) 

            // Print the results
        */ 
        

    }
    
} 
 