package chatApplication;

import java.io.*;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;

    private static int clientCount = 1;
    private String clientName;

    public ClientHandler(Socket socket) {

        this.socket = socket;

        clientName = "User-" + clientCount++;

        try {

            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(), true);

            writer.println("Welcome " + clientName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        String message;

        try {

            while ((message = reader.readLine()) != null) {

                System.out.println(clientName + ": " + message);

                ChatServer.broadcast(clientName + ": " + message);

            }

        } catch (IOException e) {

            System.out.println(clientName + " disconnected.");

        }
    }

    // Send message to this client
    public void sendMessage(String message) {

        writer.println(message);

    }
}
