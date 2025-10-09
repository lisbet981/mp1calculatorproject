import java.util.ArrayList;
import java.util.Scanner;

public class SimpleQuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n Welcome To our Question Game, here we will test your knowledge in the most bezar things that you might have known.You will be Scored on each question you get if you get a question WRONG you will get a negitive 1, ex:-1, if you get the question Correct then you gain a point, ex:+1 . Now that you understand how this works, Lets Get STARTED)\n ");
        System.out.print("Enter a Character/Nickname you would like to be called:");
        String Usersname = input.nextLine();

        System.out.println("Okay " + Usersname +", What level do you want to try, (Easy, Mediocer, Hard) \n");
        input.nextLine();

        // while (true) {
        int score = 0;
         ArrayList<String> question = new ArrayList<>();
         ArrayList<String[]> usersOptions = new ArrayList<>();
         ArrayList<String> Answer = new ArrayList<>();
         ArrayList<String> Levels = new ArrayList<>();

System.out.println("Question 1:");
        question.add("Bees have been known to fly higher than which famous mountain?");
        usersOptions.add (new String[]{"A)k2", "B)Mount Everest", "C)Makalu"});
        Answer.add("Mount Everest");
        String userAnswer = input.nextLine();
        Levels.add("Easy");
         

//       System.out.println("Question 2:");
//         question.add("How do you say \"hello\" in Japanese? \n" );
//          usersOptions.add(new String[]{"A)Kawaii", "B)Kon'nichiwa", "C)Sugoi", "D)Suteki"});
//          Answer.add("Kon'nichiwa");
//          String userAnswer = input.nextLine();
//          Levels.add("Easy");


//       System.out.println("Question 3:");
//          System.out.print("What is the largest planet in our solar system? \n" );
//          usersOptions.add (new String[]{"A)Earth", "B)Jupiter", "C)Mercury", "D) Mars"});
//          Answer.add("Jupiter");
//          String userAnswer = input.nextLine();
//          Levels.add("Easy");

// 
//       System.out.println("Question 4:");
//          question.add("Who painted the Mona Lisa? \n" );
// usersOptions.add (new String[]{"AFrida Kahlo", "B)Leonardo da Vinci", "C)Johannes Vermeer" "D)Pierre-Auguste"});
  //         Answer.add("Leonardo da Vinci");
  //         String userAnswer = input.nextLine();
  //         Levels.add("Easy");
//      
//  /*------------------------------------------------------------------------------------------------------*/
// System.out.println("Question 1:");
//        question.add("In what city does the law prohibit eating fried chicken with a fork? \n" );
//        usersOptions.add(new String[]{"A) Gainesville", "B) Lakewood", "C) New York", "D) Tokyo"});
//        Answer.add("Gainesville");
//        String userAnswer = input.nextLine();
//        Levels.add("Mediocer");

//     System.out.println("Question 2:");
   //      question.add("What animal hibernates the longest?  \n" );
//         usersOptions.add(new String[]{"A) 0 Seconds", "B) Polar bear", "C) The snail", "D) Groundhogs"});
//         Answer.add("The snail");
//      String userAnswer = input.nextLine();
//        Levels.add("Mediocer");

//         System.out.println("Question 3:");
//          question.add("What is the largest mammal on Earth now? \n" );
//         usersOptions.add (new String[]{"A)Shark", "B)Dinosaur", "C)winner dog", "D)Blue whale"});
//         Answer.add("Blue whale");
//         String userAnswer = input.nextLine();
//         Levels.add("Mediocer");

//  /*------------------------------------------------------------------------------------------------------*/
//     System.out.println("Question 1:");
//        question.add("What product did ancient Romans use as toothpaste? \n" );
//         usersOptions.add(new String[]{"A) icream ", "B) Shampo", "C) Urine", "D) Soap"});
//         Answer.add("Urine");
//         String userAnswer = input.nextLine();
//       Levels.add("Hard");

// System.out.println("Question 2:");
//        question.add("The longest hiccup attack in history lasted for how many years?\n" );
//        usersOptions.add(new String[]{"A) 30 Seconds", "B) 50 Seconds", "C) 1 Minute", "D) 68 Seconds"});
//        Answer.add("68 Seconds");
//        String userAnswer = input.nextLine();
//        Levels.add("Hard");

/*------------------------------------------------------------------------------------------------------*/
//        

//     if(score< 5){
//     System.out.println("Sorry try again next time 🥲, you finished with " + score + " Points");
//     } else {
//        System.out.println("🎊🎊🎊🎊 Congratulation you ended off on a strong note with " + score + " Points") ;
      
//     }

// System.out.println("Would you like to TRY AGAIN? (yes/no)");
//      String tryAgain = input.nextLine().trim().toLowerCase();

//      if(!tryAgain.equals("yes")){
//         System.out.println("okay then, Thanks for coming to the one and only best Password Maker 😁! GOODBYE!!!!!!");
//       break;
//     } 
//     System.out.println();
//     continue;

 for(int i = 0; i < question.size(); i++){
System.out.println("Question" + (i + 1) + ":");
System.out.println(question.get(i));

 for (String opt : usersOptions.get(i));{
  System.out.println(opt); //fix
 }  
      
System.out.println(("Your Response: "));
String userAnswer = input.nextLine();//fix

        if(userAnswer.trim().equalsIgnoreCase(userAnswer.get(i))|| userAnswer.trim().equals(String.valueOf(i + 1))){    //okay so I'm using ".trim()" so that it can ignore the little mistakes that there could be if the user places a lower case or an upper case it WON'T MATTER
            score++;
        System.out.println("🎊 YAY you have 1 point 🎊\n");
    }
     else {
      score--;
      System.out.println("Sorry you have -1 points ☹️");
    }
}
input.close();
// }//while loop

         }//D.N.T. main

    }// D.N.T class
