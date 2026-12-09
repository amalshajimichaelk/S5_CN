
import java.net.*;
import java.util.*;

public class TimeServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(9876);

        byte[] receiveData = new byte[1024];

        System.out.println("Server waiting for client...");

        DatagramPacket receivePacket =
            new DatagramPacket(receiveData, receiveData.length);

        socket.receive(receivePacket);

        System.out.println("Client connected...");

        Date date = new Date();
        String time = date.toString();

        byte[] sendData = time.getBytes();

        DatagramPacket sendPacket = new DatagramPacket(
            sendData,
            sendData.length,
            receivePacket.getAddress(),
            receivePacket.getPort()
        );

        socket.send(sendPacket);

        System.out.println("Time sent to client: " + time);

        socket.close();
    }
}
