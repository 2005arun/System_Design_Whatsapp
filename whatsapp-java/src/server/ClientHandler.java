package server;

import model.Message;
import java.io.*;
import java.net.*;
import java.util.*;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ObjectOutputStream out;
    private String username;
    private static Set<ClientHandler> clients;
    
    public ClientHandler(Socket socket, Set<ClientHandler> clients) {
        this.clientSocket = socket;
        ClientHandler.clients = clients;
    }
    
    @Override
    public void run() {
        try (
            ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream())
        ) {
            this.out = oos;
            
            // Get username from client
            this.username = (String) ois.readObject();
            System.out.println(username + " has joined the chat.");
            
            // Notify all clients about new user
            ChatServer.broadcast(new Message("Server", username + " has joined the chat"), this);
            
            // Handle messages from client
            while (true) {
                Message message = (Message) ois.readObject();
                System.out.println("[" + message.getTimestamp() + "] " + message.getSender() + ": " + message.getContent());
                ChatServer.broadcast(message, this);
            }
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(username + " has left the chat.");
            clients.remove(this);
            ChatServer.broadcast(new Message("Server", username + " has left the chat"), this);
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void sendMessage(Message message) {
        try {
            out.writeObject(message);
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
