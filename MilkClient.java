import java.net.*;
import java.util.*;

public class MilkClient{
    public static void main(String [] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter quantity of milk (in litres) : ");
        int ls = sc.nextInt();
        System.out.println("Enter fat percentage : ");
        int fat = sc.nextInt();
        String inputs = ls+","+fat;
        byte[] sendData = inputs.getBytes();
        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, ip, 1081);
        socket.send(sendPacket);

        byte [] receiveData = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
        socket.receive(receivePacket);
        String result = new String(receivePacket.getData(), 0, receivePacket.getLength());
        String outputs [] = result.split(",");
        int pricePerLitre = Integer.parseInt(outputs[0]);
        int totalPayment = Integer.parseInt(outputs[1]);

        System.out.println("----Milk Payment Details----");
        System.out.println("Milk Quantity : "+ls+" Litres");
        System.out.println("Fat Percentage : "+fat+"%");
        System.out.println("Price per litre : Rs. "+pricePerLitre);
        System.out.println("Total Payment : Rs. "+totalPayment);
        System.out.println("----------------------------");
        socket.close();
        sc.close();
    }
}