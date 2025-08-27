import java.net.*;

public class server_code {
    public static void main(String[] args) {
        try {
            try (DatagramSocket serverSocket = new DatagramSocket(9876)) {
                byte[] receiveBuffer = new byte[1024];

                System.out.println("UDP Server is running... Waiting for client messages.");

                while (true) {
                    DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                    serverSocket.receive(receivePacket);

                    String clientMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
                    System.out.println("Client says: " + clientMessage);
                }
            }

            // serverSocket.close(); // This will never be reached unless you break the loop
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
