import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    static final String StudentGradeTracker = "tasks.txt";
    static ArrayList<String> task = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome, here you will be able to see your grade and what's your average letter Grade;");
        System.out.print("What's your First and Last name?");
        String Student1name= input.nextLine();

        System.out.print("how old are you?");
        String Student1age = input.nextLine();

        System.out.print("what is your current grade in math? ");
        String Student1MathGrade = input.nextLine();

        System.out.print("What is your current grade in Science?");
        String Student1ScienceGrade = input.nextLine();

        System.out.print("What is your current grade in Science?");
        String Student1HistoryGrade = input.nextLine();

        System.out.println("Good job " + Student1name + " You are in an");
    }
}
