import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SimpleQuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n Welcome To our Question Game, here we will test your knowledge in the most bezar things that you might have known.You will be Scored on each question you get if you get a question WRONG you will get a negitive 1, ex:-1, if you get the question Correct then you gain a point, ex:+1 . Now that you understand how this works, Lets Get STARTED)\n ");
        System.out.print("Enter a Character/Nickname you would like to be called:");
        String Usersname = input.nextLine();
        input.nextLine();

        System.out.println("Okay " + Usersname +", Let's Start off with our first question\n");
        input.nextLine();

System.out.println("Question 1:");
        System.out.print("Bees have been known to fly higher than which famous mountain?\n");
        List<String> firstquestion = new ArrayList<>();
        firstquestion.add("k2");
        firstquestion.add("Mount Everest");
        firstquestion.add("Makalu");

        for(String str : firstquestion ){
        System.out.println(str + " " );
    }
      String FirstResponce = input.nextLine();

        if(FirstResponce.trim().equalsIgnoreCase("Mount Everest.")){    //okay so I'm using ".trim()" so that it can ignore the little mistakes that there could be if the user places a lower case or an upper case it WON'T MATTER
            System.out.println("Sorry you have -1 points\n");       
         } 
          else {
           System.out.println("YAY you have 1 point\n");
        }

 /*------------------------------------------------------------------------------------------------------*/
System.out.println("Question 2:");
       System.out.print("The longest hiccup attack in history lasted for how many years?\n" );
        List<String> secondquestion = new ArrayList<>();
        secondquestion.add("30 Seconds");
        secondquestion.add("50 Seconds");
        secondquestion.add("1 Minute");
        secondquestion.add("68 Seconds");

        for(String str : secondquestion){
            System.out.println( str + " ");
        }
     String SecondResponce = input.nextLine();

     if(SecondResponce.trim().equalsIgnoreCase("68 Seconds")){ // "Answer: 68."
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
System.out.println("Question 3:");
       System.out.print("In what city does the law prohibit eating fried chicken with a fork? \n" );
        List<String> thirdquestion = new ArrayList<>();
        thirdquestion.add(" Gainesville"); 
        thirdquestion.add("Lakewood");
        thirdquestion.add("New York");
        thirdquestion.add("Tokyo");

        for(String str : thirdquestion){
            System.out.println( str + " ");
        }
     String thirdResponce = input.nextLine();

     if(thirdResponce.trim().equalsIgnoreCase("Gainesville")){ //Correct answer: Gainesville, Georgia
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
    System.out.println("Question 4:");
       System.out.print("What animal hibernates the longest? \n" );
        List<String> forthquestion = new ArrayList<>();
        forthquestion.add("30 Seconds");
        forthquestion.add("Polar bear");
        forthquestion.add(" The snail ");
        forthquestion.add("Groundhogs");

        for(String str : forthquestion){
            System.out.println( str + " ");
        }
     String forthResponce = input.nextLine();

     if(forthResponce.trim().equalsIgnoreCase(" The snail ")){ // "Answer: The snail"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
    System.out.println("Question 5:");
       System.out.print("What product did ancient Romans use as toothpaste? \n" );
        List<String> fithquestion = new ArrayList<>();
        fithquestion.add("icream");
        fithquestion.add("Shampo");
        fithquestion.add("Urine");
        fithquestion.add("Soap");

        for(String str : fithquestion){
            System.out.println( str + " ");
        }
     String fithResponce = input.nextLine();

     if(fithResponce.trim().equalsIgnoreCase("Urine")){ // "Answer: Urine"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
        System.out.println("Question 6:");
       System.out.print("How do you say \"hello\" in Japanese? \n" );
        List<String> sixthquestion = new ArrayList<>();
        sixthquestion.add("Kawaii");
        sixthquestion.add("Kon'nichiwa");
        sixthquestion.add("Sugoi");
        sixthquestion.add("Suteki");

        for(String str : sixthquestion){
            System.out.println( str + " ");
        }
     String sixthResponce = input.nextLine();

     if(sixthResponce.trim().equalsIgnoreCase("Kon'nichiwa")){ // "Answer: Kon'nichiwa"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
        System.out.println("Question 7:");
       System.out.print("Who painted the Mona Lisa? \n" );
        List<String> seventhquestion = new ArrayList<>();
        seventhquestion.add("Frida Kahlo");
        seventhquestion.add("Leonardo da Vinci");
        seventhquestion.add("Johannes Vermeer");
        seventhquestion.add("Pierre-Auguste");

        for(String str : seventhquestion){
            System.out.println( str + " ");
        }
     String seventhResponce = input.nextLine();

     if(seventhResponce.trim().equalsIgnoreCase("Leonardo da Vinci")){ // "Answer:Leonardo da Vinci"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
        System.out.println("Question 8:");
       System.out.print("What is the largest planet in our solar system? \n" );
        List<String> eigthquestion = new ArrayList<>();
        eigthquestion.add("Earth");
        eigthquestion.add("Jupiter");
        eigthquestion.add("Mercury");
        eigthquestion.add("Mars");

        for(String str : eigthquestion){
            System.out.println( str + " ");
        }
     String eightResponce = input.nextLine();

     if(eightResponce.trim().equalsIgnoreCase("Jupiter")){ // "Answer: Jupiter"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

 /*------------------------------------------------------------------------------------------------------*/
        System.out.println("Question 9:");
       System.out.print("What is the largest mammal on Earth now? \n" );
        List<String> ninthquestion = new ArrayList<>();
        ninthquestion.add("Shark");
        ninthquestion.add("Dinosaur");
        ninthquestion.add("winner dog");
        ninthquestion.add("Blue whale");

        for(String str : ninthquestion){
            System.out.println( str + " ");
        }
     String ninthResponce = input.nextLine();

     if(ninthResponce.trim().equalsIgnoreCase("Blue whale")){ // "Answer:Blue whale"
     System.out.println("YAY you have 1 point\n");
    }
     else {
      System.out.println("Sorry you have -1 points");
    }

    // System.out.println("🎊🎊🎊🎊 Congratulation you ended off on a strong note" + points); fix tmr

    }//D.N.T. main

    }// D.N.T class
