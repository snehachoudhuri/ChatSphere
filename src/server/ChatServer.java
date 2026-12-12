
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        ExecutorService pool = Executors.newCachedThreadPool();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("================================");
            System.out.println("       ChatSphere Server");
            System.out.println("================================");
            System.out.println("Server running on port " + PORT);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println(
                    "New client connected: " +
                    clientSocket.getRemoteSocketAddress()
                );

                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
