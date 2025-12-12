/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neighboringsystem;

/**
 *
 * @author Harry
 */
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

public class Server {

    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("SERVER STARTED. Waiting for reports on port " + port + "...");

            while (true) {
                Socket clientSocket = server.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Handle each client on a separate thread
                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ==========================
// HANDLE EACH CLIENT
// ==========================
class ClientHandler implements Runnable {

    private Socket client;

    public ClientHandler(Socket socket) {
        this.client = socket;
    }

    @Override
    public void run() {
        try {
            ObjectInputStream in = new ObjectInputStream(client.getInputStream());

            // Read the HashMap sent by the client
            Object data = in.readObject();

            if (data instanceof HashMap) {
                HashMap<String, String> report = (HashMap<String, String>) data;

                System.out.println("\n===== REPORT RECEIVED =====");
                System.out.println("Reporter Name: " + report.get("name"));
                System.out.println("Incident Type: " + report.get("incident"));
                System.out.println("Field1: " + report.get("field1"));
                System.out.println("Field2: " + report.get("field2"));
                System.out.println("File Path: " + report.get("filepath"));
                System.out.println("Description: " + report.get("description"));
                System.out.println("============================\n");
            }

            in.close();
            client.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

