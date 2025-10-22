package codeAlongs;
import java.security.PublicKey;
import java.util.LinkedList;
import java.util.List;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}
class SinglyLinkList{
    Node head;
    //Insert at the end
    public void insert(String data) { // change this to make it int//
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node current = head;
        while(current.next !=null){
            current = current.next;
        }
        current.next = newNode;
    }

    // Delete first occurrence of a value//
    public void delete(String key) { // Changes this to make it and int//
        if (head == null) return;

        if(head.data == key){
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null && current.next.data != key){
            current = current.next;
        }

        if(current.next != null){
            current.next = current.next.next;
        }
    }

    //Traverse and print//
    public void display(){
        Node current = head;
        while(current != null){
            System.out.println(current.data + "->");
            current = current.next;
        }
        System.out.println("null");
    }
  
}// end of SinglyLinkList


public class CodeAlong {
    public class LinkedListExample {
    
         public static void main(String[] args) {
        SinglyLinkList fruits = new SinglyLinkList();
        fruits.insert("Apples");
        fruits.insert("Blue Berries");
        fruits.insert("Kiwi");
        System.out.println("Singly Linked List Ater Insersion:");
        fruits.display();
        fruits.delete("Apples");
        System.out.println();
        fruits.display();

    }// end of main
            // Declaing the linked list

            List<String> cars = new LinkedList<>();
            // or u can use -> LinkedList<String> cars = new LinkedList<>();
            
           /* .add (): Add Elements using
            // cars.add("Volvo");
            // cars.add("BMW");
            // cars.add("Ford");
            // System.out.println(cars);
            */

            /*.get():Access elements
            cars.get(2);
            System.out.println(cars.get(2));
            */

            
            /* .set():Update elements
                cars.set(0, "Waggoner");
                System.out.println(cars);
            */

            /* .Size(): check list size
                int listSize = cars.size();
                System.out.println(listSize);
            */
    
            /*  .remove():Remove Specific elemets
                cars.remove(2);
                System.out.println(cars);
            */
            /*  .clear():Clear all elements in the list 
                car.clear();
                System.out.println(cars);
            */

        }
        


    
}
