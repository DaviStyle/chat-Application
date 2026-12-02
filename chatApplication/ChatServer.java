package chatApplication;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ChatServer {

    private static final int PORT = 1234;

    // Store all connected clients
    static ArrayList<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {

        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Chat Server Started...");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected!");

                ClientHandler clientThread = new ClientHandler(socket);

                clients.add(clientThread);

                // Start client thread
                clientThread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Broadcast message to all clients
    public static void broadcast(String message) {

        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }
}
