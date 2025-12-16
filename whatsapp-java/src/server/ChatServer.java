package server;

import java.io.*;
import java.net.*;
import java.util.*;
import model.Message;

public class ChatServer {
    private static final int PORT = 12345;
    private static final Set<ClientHandler> clients = new HashSet<>();
    
    public static void main(String[] args) {
        System.out.println("WhatsApp Server is running...");
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket);
                
                ClientHandler clientHandler = new ClientHandler(clientSocket, clients);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void broadcast(Message message, ClientHandler excludeClient) {
        for (ClientHandler client : clients) {
            if (client != excludeClient) {
                client.sendMessage(message);
            }
        }
    }
}
