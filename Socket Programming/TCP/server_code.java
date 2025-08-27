import java.net.*;
import java.io.*;
public class server_code {
    public static void main(String[] args) {
       try {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server started. Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected");

        DataInputStream inputStream = new DataInputStream(socket.getInputStream());
        String messString = "";
        
        while (!messString.equals("Over")) {
            messString = inputStream.readUTF();
            System.out.println("Client says: " + messString);  
        }

        inputStream.close();
        socket.close();
        serverSocket.close();
        System.out.println("Connection closed.");
        

       } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
       }
    }
}
