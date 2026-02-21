import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatServer {
    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server started. Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected.");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        String message;

        while (true) {

            if (in.ready()) {
                message = in.readLine();
                System.out.println("Client: " + message);
            }

            if (System.in.available() > 0) {
                message = sc.nextLine();
                out.println(message);
            }
        }
    }
}
