import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);
        System.out.println("Chat Server Started...");

        while (true) {
            Socket socket = server.accept();

            System.out.println("New client connected");

            ClientHandler client = new ClientHandler(socket);
            clients.add(client);
            client.start();
        }
    }

    static void broadcast(String msg, ClientHandler sender) {

        for (ClientHandler c : clients) {
            if (c != sender) {
                c.out.println(msg);
            }
        }
    }
}

class ClientHandler extends Thread {

    Socket socket;
    PrintWriter out;
    String name = "Client";

    ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void run() {

        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            name = in.readLine();

            ChatServer.broadcast(name + " joined the chat", this);

            String msg;

            while ((msg = in.readLine()) != null) {
                ChatServer.broadcast(name + ": " + msg, this);
            }

        } catch (Exception e) {
        } finally {
            ChatServer.clients.remove(this);
            ChatServer.broadcast(name + " left the chat", this);

            try {
                socket.close();
            } catch (Exception e) {
            }
        }
    }
}
