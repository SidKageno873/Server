import java.io.*;
import java.net.Socket;

public class ClientApp {
    public static void main(String[] args) {
        final String host = "localhost";
        final int port = 8080;
        final String clientName = "JavaClient";

        try (Socket socket = new Socket(host, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to server on port " + port);

            out.println(clientName);
            System.out.println("Sent to server: " + clientName);

            String response = in.readLine();
            System.out.println("Server response: " + response);

        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}