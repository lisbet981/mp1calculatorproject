import java.io.*;
import java.util .*;

public class FileExample {

// File Name
private static final String FILE_NAME = "tasks.txt";
// ArrayList
private static ArrayList<String> tasks = new ArrayList<>();

public static void main (String[] args) throws IOException {
loadTask();
Scanner sc = new Scanner (System.in) ;
boolean running = true;

while (running) {
// MENU
// --- > Menu List
// -- > User Input
// IF/ELSE or SWITCH for the menu
}
sc.close();
//  saveTask();
// Close Scanner
}// END OF MAIN

//----------FUNCTIONS------------

/*
 * .remove()
 * .canRead()
 * .add()
 * .isEmpty
 */

// Function 1 - loadTask ()
private static void loadTask() throws IOException {
    File file = new File(FILE_NAME);
    if (file.exists()) {
        Scanner fileReader = new Scanner(file);
        while (fileReader.hasNextLine()) {
            tasks.add(fileReader.nextLine());
        }
        fileReader.close();
    }
 }

// Function 2 - saveTask ()
private static void saveTask() throws IOException { 
    BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
    for (String task : tasks);{
       writer.write(task);
    writer.newLine();  
    }
     System.out.println("Task saved ");
   writer.close();
}

// Function 3 - viewTask ()
private static void viewTask() { 
    if(tasks.isEmpty()) System.out.println("No task.");
    else for (int i = 0; i < tasks.size(); i++){
        System.out.println((i + 1) + ". " + tasks.get(i));
    }
}


// To load the File

// To save the File

// To view the File

// Function 4 - addTask () to the file
// Function 5 - removeTask () information from the file
// Error Handling
// To add information
// To remove

//----------------OTHER REQUIREMENTS---------------

// Function 6 - check the status of the task
// Function 7 - check the status of the task
// Function 8 - check the status of the task

//----------------ADDITIONAL FEATURES--------------

// Function 9 - priorityTask ()
// Function 10 - searchTask()
// Function 11 - sortTask ()

}//END OF CLASS