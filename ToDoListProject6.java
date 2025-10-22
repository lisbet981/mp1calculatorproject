import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListProject6 {
  private static String txt; // added
  static final String ToDoList = "tasks.txt";
  static ArrayList<String> tasks = new ArrayList<>();
static Scanner input = new Scanner(System.in);
  public static void main(String[] args) throws FileNotFoundException {
 loadTask();

    System.out.println("Welcome, Here You Will Be Able To Create Your Personal To-Do List📋✔️ ");
        System.out.print("What Type of \"To-Do List\" would you like to create (Work, Chores, or Task)?");
         
    int choice;
    do {
      System.out.println("------------To Do List Menu------------");
      System.out.println("1) Add Tasks " );
      System.out.println("2) Remove Task");
      System.out.println("3) Mark Tasks");
      System.out.println("4) Exit");
      System.out.print("4) Enter: ");
       choice = input.nextInt();
      input.nextLine();

      //fix tmr 
      switch(choice){
          case 1 -> addTask(); //Done working on this  
                // case 2 -> removeTask();
                // case 3 -> markTaskAsDone();
                // case 4 -> saveTasksToFile();
                default -> System.out.println("Invalid choice. Try again.");
                 
            }

    } while (choice != 4);
           System.out.println("Goodbye!");
    input.close();
  }// main end

public static void loadTask() throws FileNotFoundException{
  File file = new File(ToDoList);
  if(file.exists()){
    Scanner fileReader = new Scanner(file);
    while (fileReader.hasNextLine()) {
      tasks.add(fileReader.nextLine());
    }
    fileReader.close();
  }

}
    
static void addTask() {
  System.out.println("Enter Task Description: ");
  String desc = input.nextLine();
  System.out.print("Enter Priority(High/Medium/Low):");
  String priority = input.nextLine().trim();
  while (!priority.equalsIgnoreCase("High") && !priority.equalsIgnoreCase("Medium")
      && !priority.equalsIgnoreCase("Low")) {
    System.out.println("Invalid priority. Enter High, Medium, or Low:");
    priority = input.nextLine().trim();
  }
  tasks.add(desc + "- Priority: " + priority);
  System.out.println("Task added ✅");
}


}// class end

// System.out.println("Great choice on chosing" + typeofList + " To-Do List ");
    // System.out.print("What Task would you want to be placed as Top Priority?");
    // String priority = input.nextLine();
    // System.out.print("What other task would you want to place on your " + typeofList + " To-Do List ?");
    // String NonePriorityTask = input.nextLine();