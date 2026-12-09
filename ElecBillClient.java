import java.io.*;
import java.net.*;
import java.util.*;
public class ElecBillClient {
    public static void main(String [] args) throws Exception{
        Socket socket = new Socket("localhost", 4321);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the consumer number : ");
        String cons_num = sc.nextLine();
        System.out.println("Enter the no. of units consumed : ");
        int units = sc.nextInt();

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF(cons_num);
        out.writeInt(units);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        int bill = in.readInt();

        System.out.println("----Electricity Bill Details----");
        System.out.println("Consumer Number : "+cons_num);
        System.out.println("Total units : "+units);
        System.out.println("Total Bill : Rs. "+bill);
        System.out.println("--------------------------------");
        
        sc.close();
        socket.close();
    }
}
