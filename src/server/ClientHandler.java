
package server;

import java.io.*;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {

    private static final Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    private final Socket socket;
    private PrintWriter output;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try (
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            )
        ) {

            output = new PrintWriter(socket.getOutputStream(), true);

            username = input.readLine();

            if (username == null || username.isBlank()) {
                return;
            }

            username = username.trim();

            clients.add(this);

            System.out.println(username + " joined the chat.");

            broadcast("SERVER: " + username + " joined the chat!");

            String message;

            while ((message = input.readLine()) != null) {

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }

                System.out.println(username + ": " + message);

                broadcast(username + ": " + message);
            }

        } catch (IOException e) {
            System.out.println("Connection lost: " + username);
        } finally {

            if (clients.remove(this)) {
                broadcast("SERVER: " + username + " left the chat.");
            }

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing connection.");
            }
        }
    }

    private void broadcast(String message) {

        for (ClientHandler client : clients) {

            synchronized (client.output) {
                client.output.println(message);
            }
        }
    }
}
