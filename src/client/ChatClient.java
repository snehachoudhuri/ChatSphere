
package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.print("Enter your username: ");
            String username = scanner.nextLine().trim();

            if (username.isBlank()) {
                System.out.println("Username cannot be empty.");
                return;
            }

            output.println(username);

            System.out.println("Connected to ChatSphere!");
            System.out.println("Type /quit to leave.");
            System.out.println("--------------------------------");

            Thread receiver = new Thread(() -> {

                try {
                    String message;

                    while ((message = input.readLine()) != null) {
                        System.out.println("\n" + message);
                    }

                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            while (scanner.hasNextLine()) {

                String message = scanner.nextLine();

                output.println(message);

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Unable to connect. Is the server running?"
            );
        }
    }
}
