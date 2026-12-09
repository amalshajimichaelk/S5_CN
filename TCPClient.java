import java.io.*;
import java.net.*;
import java.util.*;
public class TCPClient {
    public static void main(String []  args) throws Exception{
        Socket socket = new Socket("localhost", 9003);
        System.out.println("Connected to the Server...");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeInt(num);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        String oddOrEven = in.readUTF();
        System.out.println("The given number is : "+oddOrEven);
        sc.close();
        socket.close();
    }
}