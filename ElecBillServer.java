import java.io.*;
import java.net.*;
public class ElecBillServer {
    public static void main(String [] args) throws Exception{
        ServerSocket server = new ServerSocket(4321);
        System.out.println("Server started...");
        Socket socket = server.accept();
        System.out.println("Client connected...");
        DataInputStream in = new DataInputStream(socket.getInputStream());
        String cons_num = in.readUTF();
        int units = in.readInt();
        int bill=0;
        
        if(units<=100){
            bill=units*2;
        }
        else if (units<=200) {
            bill=(100*2)+((units-100)*3);
        }     
        else{
            bill=(100*2)+(100*3)+((units-200)*5);
        }   
        System.out.println("----Electricity Bill Details----");
        System.out.println("Consumer Number : "+cons_num);
        System.out.println("Total units : "+units);
        System.out.println("Total Bill : Rs. "+bill);
        System.out.println("--------------------------------");

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeInt(bill);
        System.out.println("Bill amount sent to the client...");
        socket.close();
        server.close();
    }
}
