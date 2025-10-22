package codeAlongs;
// import java.util.LinkedList;
// import java.util.ArrayList;

import java.util.Arrays;

public class CodeAlongExamples {
     public static void main(String[] args) {

//-------------------------------------------------------------------//
// import java.util.*;
// public class ListExample{
//     public static void main(String[] args) {
// List<String> groceries = new ArrayList<>();
// groceries.add("Cheese"); //0
// groceries.add("Mayo");  //1
// groceries.add("Milk");  //2
// groceries.add(1, "Bacon"); //It will output "cheese mayo, Bacon, Milk"
// groceries.set(2, "eggs"); // The out put
// groceries.remove(2); // removes eggs
// System.out.println(groceries. indexOf("Cheese"));
// System.out.println(groceries.get(1));
// System.out.println(groceries.contains("eggs")); // output will be false

// // Tradition For loop
// for(int i = 0; i< groceries.size(); i++){
//     System.out.println("index " + i + "Value: " + groceries.get(i));
// }

// //Enhanced For Loop
// for(String str : groceries){
//     System.out.println( str + "");
// }


// System.out.println(groceries);
// }
// }

//----------------------------------------------------------------------------------------//
        // // INSIDE THE MAIN
        // class Student {
        //     String name;
        //     int age;
        //     // Constructor
        //     public Student(String name, int age) {
        //     this.name = name;
        //     this.age = age;
        //     }
        //     // Method to display student info
        //     public void displayInfo() {
        //         System.out.println("Name: " + name + ", Age: " + age);

        //     }
        // }

        // Student[] students = new Student[5];

        // // Initialize each element (object) in the array
        // students[0] = new Student("Alice", 20);
        // students[1] = new Student("Bob", 21);
        // students[2] = new Student("Charlie", 19);
        // students[3] = new Student("Diana", 22);
        // students[4] = new Student("Ethan", 20);

        // // Traverse and display student info
        // for (Student s : students) {
        //     s.displayInfo();
        // }

        // //Searching in Arrays: Linear Search (Primitive)
        //     int[] numbers = {5, 8, 12, 3, 9};
        //     int key = 12;
        //     boolean found = false;
        //     for (int num : numbers) {
        //     if (num == key) {
        //     found = true;
        //     break;
        //     }
        //     }
        //    System.out.println(found ? "Found!" : "Not Found.");

        // //Searching in Arrays: Linear Search (Custom Object)
        // for (Student s : students) {
        // if (s.name.equals("Alice")) {
        // System.out.println("Found Alice!");
        // break;
        // }
        // }
//-----------------------------------------------------------------------------------//

            // int[] original = {1, 2, 3, 4, 5};
            // int[] copy = new int[original.length];

            // System.arraycopy(original, 0, copy, 0, original.length);

            // int[] original2 = {1, 2, 3};
            // int[] copy2 = Arrays.copyOf(original, 5);

            //  int[] original3 = {10, 20, 30, 40, 50};
            //  int[] subArray = Arrays.copyOfRange(original, 1, 4); // {20, 30, 40}

            // int[] original4 = {1, 2, 3};
            // int[] copy4 = new int[original4.length];

            //     for (int i = 0; i < original4.length; i++) {
            //     copy4[i] = original4[i];
            //     }

            //     for (int s : copy4) {
            //         System.out.println(s);
            //     }
//--------------------------------------------------------------------------------------------//

// int[] a = {0, -1}; // -1 is 4294967295 unsigned
//  int[] b = {0, 1};
// int result = Arrays.compareUnsigned(a, b);

//  if (result < 0) {
//  System.out.println("a < b");
//  } else if (result > 0) {
//  System.out.println("a > b");
//  } else {
//  System.out.println("a == b");
//  }

    }// end main
}// end class


