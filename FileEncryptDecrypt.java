import java.io.*;
import java.util.Scanner;

public class FileEncryptDecrypt {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        System.out.print("Choose (E)ncrypt or (D)ecrypt: ");
        char choice = sc.next().charAt(0);

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        StringBuilder content = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            content.append(line).append("\n");
        }
        br.close();

        String result = "";

        if (choice == 'E' || choice == 'e')
            result = process(content.toString(), 3);
        else if (choice == 'D' || choice == 'd')
            result = process(content.toString(), -3);
        else {
            System.out.println("Invalid choice");
            sc.close();
            return;
        }

        String newFile = (choice == 'E' || choice == 'e') ? "encrypted.txt" : "decrypted.txt";

        BufferedWriter bw = new BufferedWriter(new FileWriter(newFile));
        bw.write(result);
        bw.close();

        System.out.println("Operation completed. Output saved in " + newFile);

        sc.close();
    }

    public static String process(String text, int shift) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            sb.append((char) (c + shift));
        }

        return sb.toString();
    }
}
