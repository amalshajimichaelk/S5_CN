import java.io.*;
import java.net.*;

public class TCPServer{
    public static void main(String [] args) throws Exception{
        ServerSocket server = new ServerSocket(9003);
        System.out.println("Sever Waiting for connection...");

        Socket socket = server.accept();
        System.out.println("Client connected...");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        int num = in.readInt();
        System.out.println("Receved number : "+num);
        String oddOrEven;
        if(num%2==0){
            oddOrEven="Even";
        }
        else{
            oddOrEven="Odd";
        }
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF(oddOrEven);
        System.out.println("The given number is : "+oddOrEven);
        System.out.println("The output is sent to the client...");
        socket.close();
        server.close();
    }
}