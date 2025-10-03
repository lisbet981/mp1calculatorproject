import java.security.SecureRandom;
import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {
static String UPPERCASE_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
static String LOWECASE_ALPHABET = "abcdefghijklmnopqrstuvwxz";
static String NUMBERS = "0123456789";
static String SPECIALCHARACTERS = "!@#$%^&*()";


public static void main(String[] args){
Scanner input = new Scanner(System.in);
SecureRandom random = new SecureRandom();
Random Password = new Random();

System.out.println("You have come to the right place to Create a 👩‍💻Password!\n");

System.out.print("How long would you like your Password to be?");
int length = Integer.parseInt(input.nextLine());

System.out.print("How many Uppercase's would you want?");
int numUppercase = Integer.parseInt(input.nextLine());

System.out.print("How many lowercase's would you want?");
int numLowercase = Integer.parseInt(input.nextLine());

System.out.print("How many Numbers would you want?");
int numbers =Integer.parseInt(input.nextLine());

System.out.print("How many special characters whould you want?");
int specialCharacters = Integer.parseInt(input.nextLine());

//this is what's setting up the base on the users input 
StringBuilder password = new StringBuilder();

for (int i = 0; i < numUppercase; i++){
password.append(UPPERCASE_ALPHABET.charAt(random.nextInt(UPPERCASE_ALPHABET.length())));
}
for (int i = 0; i < numLowercase; i++){
password.append(LOWECASE_ALPHABET.charAt(random.nextInt(LOWECASE_ALPHABET.length())));
}
for(int i = 0; i < numbers; i++){
    password.append(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
}
for (int i=0; i < specialCharacters; i++){
    password.append(SPECIALCHARACTERS.charAt(random.nextInt(SPECIALCHARACTERS.length())));
}

    String finalpassword = shuffleString(password.toString(), random);
    System.out.println("\n Your Final Password is: " + finalpassword);

}//don't touch
}// don't touch

 private static String shuffleString(String input, SecureRandom random) {
}

// String OutCome = UPPERCASE_ALPHABET + LOWECASE_ALPHABET + NUMBERS  + SPECIALCHARACTERS;
// SecureRandom PasswordGenerator = new SecureRandom();





