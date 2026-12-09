
import java.net.*;

public class TimeClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();

        String message = "Give me current time";
        byte[] sendData = message.getBytes();

        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket sendPacket =
            new DatagramPacket(sendData, sendData.length, ip, 9876);

        socket.send(sendPacket);

        byte[] receiveData = new byte[1024];

        DatagramPacket receivePacket =
            new DatagramPacket(receiveData, receiveData.length);

        socket.receive(receivePacket);

        String time = new String(
            receivePacket.getData(), 0, receivePacket.getLength()
        );

        System.out.println("Current Date and Time: " + time);

        socket.close();
    }
}
