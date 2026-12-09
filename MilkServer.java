import java.net.*;
public class MilkServer{
    public static void main(String [] args) throws Exception{
        DatagramSocket socket = new DatagramSocket(1081);
        System.out.println("Server Started...");
        byte [] receiveData = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
        socket.receive(receivePacket);
        String str = new String(receivePacket.getData(), 0, receivePacket.getLength());
        String values [] = str.split(",");
        int ls = Integer.parseInt(values[0]);
        int fat = Integer.parseInt(values[1]);
        int pricePerLitre=40;
        if(fat>4){
            pricePerLitre+=2;
        }
        int totalPayment = ls*pricePerLitre;
        String result = pricePerLitre+","+totalPayment;
        byte[] sendData = result.getBytes();
        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, receivePacket.getAddress(), receivePacket.getPort());
        socket.send(sendPacket);
        System.out.println("----Milk Payment Details----");
        System.out.println("Milk Quantity : "+ls+" Litres");
        System.out.println("Fat Percentage : "+fat+"%");
        System.out.println("Price per litre : Rs. "+pricePerLitre);
        System.out.println("Total Payment : Rs. "+totalPayment);
        System.out.println("----------------------------");
        socket.close();
    }
}
