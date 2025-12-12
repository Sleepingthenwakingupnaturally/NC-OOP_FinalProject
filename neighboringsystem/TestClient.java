/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package neighboringsystem;

/**
 *
 * @author Marquis
 */
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TestClient {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- CLIENT LAPTOP ---");
        System.out.print("Enter IP Address of Laptop A (e.g., 192.168.1.5): ");
        String serverIP = scanner.nextLine();
        int port = 5000;

        try {
            System.out.println("Attempting to connect to " + serverIP + "...");
            Socket socket = new Socket(serverIP, port);
            System.out.println("SUCCESS! Connected to Server.");

            // Output stream (Sending data to server)
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            
            // Input stream (Receiving data from server)
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 1. START LISTENER THREAD
            // This allows us to receive messages from Server at any time
            Thread listener = new Thread(() -> {
                try {
                    String msgFromServer;
                    while ((msgFromServer = in.readLine()) != null) {
                        System.out.println("\n[SERVER]: " + msgFromServer);
                        System.out.print("Type message: "); // Reprompt for UI neatness
                    }
                } catch (IOException e) {
                    System.out.println("\nServer connection closed.");
                    System.exit(0);
                }
            });
            listener.start();

            // 2. MAIN LOOP (SENDING MESSAGES)
            System.out.print("Type message: ");
            while (scanner.hasNextLine()) {
                String message = scanner.nextLine();
                out.println(message);
            }

        } catch (UnknownHostException e) {
            System.out.println("Error: Could not find IP " + serverIP);
        } catch (IOException e) {
            System.out.println("Error: Connection Failed. Check Firewall on Laptop A.");
            e.printStackTrace();
        }
    }
}
