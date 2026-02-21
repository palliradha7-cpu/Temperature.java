import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()-_=+<>?/";

        String allCharacters = "";

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include lowercase letters? (yes/no): ");
        String useLower = sc.next();

        System.out.print("Include uppercase letters? (yes/no): ");
        String useUpper = sc.next();

        System.out.print("Include numbers? (yes/no): ");
        String useNumbers = sc.next();

        System.out.print("Include special characters? (yes/no): ");
        String useSpecial = sc.next();

        if (useLower.equalsIgnoreCase("yes")) {
            allCharacters += lowercase;
        }

        if (useUpper.equalsIgnoreCase("yes")) {
            allCharacters += uppercase;
        }

        if (useNumbers.equalsIgnoreCase("yes")) {
            allCharacters += numbers;
        }

        if (useSpecial.equalsIgnoreCase("yes")) {
            allCharacters += special;
        }

        if (allCharacters.length() == 0) {
            System.out.println("Error: No character types selected!");
            return;
        }

        String password = "";

        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(allCharacters.length());
            password += allCharacters.charAt(index);
        }

        System.out.println("Generated Password: " + password);

        sc.close();
    }
}
