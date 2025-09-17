/*
 * Name:Lisbet Bautista
 * Date: 9/21/25 @ 11:59pm
 * Version: v1
 * SOURCES USED: IDK right now 
 * Comment: After an operation that works for a spicifice part of the code You will write a Comment
 */
   // int number1 = 20;
      // int number2 = 50;
      // int number3 = 10;
      // int number4 = 90;
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args){
      Scanner input = new Scanner(System.in); // will be needed for all the inputs of the user 
      Random random = new Random(); // this will be needed as well for the Random numbers

      //This is when the Enter name will start 
      System.out.println("Enter Character name:  ");
        String charactername = input.nextLine();
  //This would be the text that I will want my user to see when opening the Game 
        System.out.print("Lets Get Started" + charactername + ", Welcome To Number Guessing Game, In this Game you will have to Guess a number between 1–100.\n "+
         "But know that this game won't be EASY! You will only have (5 lives) to Guss correctly, I will help you if your number is getting closer by saying HIGHER or LOWER.\n" +
          "Now Lets Get Started," );

        
          System.out.print("Enter your first guess: ");
          String FirstGuess = input.nextLine();
 
          Random random = new Random();
          int randomNumber = random.nextInt(100) + 1;
           
         
          if( randomNumber < 25 ){
           System.out.println("HIGHER");
          }else if (25 > randomNumber){
            System.out.println("LOWER");
          } else if(FirstGuess = randomNumber ) {
            System.out.println(randomNumber);
          }
          

        input.close();

    }
}


