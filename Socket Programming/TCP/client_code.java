import java.net.*;
import java.io.*;

public class client_code {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to the server.");

            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

            String message = "";

            while (!message.equals("Over")) {
                System.out.print("Enter message: ");
                message = reader.readLine();
                output.writeUTF(message);
            }
            output.close();
            socket.close();
            System.out.println("Disconnected from server.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
