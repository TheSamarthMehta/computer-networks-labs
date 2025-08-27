import java.net.*;
import java.util.Scanner;

public class client_code {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");

            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Enter your message: ");
                String message = scanner.nextLine();

                byte[] sendBuffer = message.getBytes();

                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, 9876);
                clientSocket.send(sendPacket);
            }
            clientSocket.close();
            System.out.println("Message sent to server.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
