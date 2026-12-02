package chatApplication;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {
        Socket socket = null;
        Scanner scanner = null;

        try {

            socket = new Socket("localhost", 1234);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    socket.getOutputStream(), true);

            scanner = new Scanner(System.in);

            // Thread to receive messages
            Thread receiveThread = new Thread(() -> {

                String serverMessage;

                try {

                    while ((serverMessage = reader.readLine()) != null) {

                        System.out.println(serverMessage);

                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }

            });

            receiveThread.start();

            // Send messages
            while (true) {

                String message = scanner.nextLine();

                writer.println(message);

            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (socket != null)
                    socket.close();
                if (scanner != null)
                    scanner.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
