package client;

import model.Message;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ChatClient extends JFrame implements MessageListener, ActionListener {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12345;
    
    private String username;
    private ObjectOutputStream out;
    private JTextArea chatArea;
    private JTextField inputField;
    
    public ChatClient() {
        // Get username
        username = JOptionPane.showInputDialog(this, "Enter your username:");
        if (username == null || username.trim().isEmpty()) {
            System.exit(0);
        }
        
        // Setup GUI
        setTitle("WhatsApp Clone - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        
        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.addActionListener(this);
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(this);
        
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);
        
        // Connect to server
        connectToServer();
    }
    
    private void connectToServer() {
        try {
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            out = new ObjectOutputStream(socket.getOutputStream());
            
            // Send username to server
            out.writeObject(username);
            out.flush();
            
            // Start message listener thread
            new Thread(new ServerListener(socket, this)).start();
            
        } catch (IOException e) {
            onError("Failed to connect to server: " + e.getMessage());
            System.exit(1);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String message = inputField.getText().trim();
        if (!message.isEmpty()) {
            try {
                Message msg = new Message(username, message);
                out.writeObject(msg);
                out.flush();
                inputField.setText("");
            } catch (IOException ex) {
                onError("Failed to send message: " + ex.getMessage());
            }
        }
    }
    
    @Override
    public void onMessageReceived(Message message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(message + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }
    
    @Override
    public void onError(String errorMessage) {
        JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatClient client = new ChatClient();
            client.setVisible(true);
        });
    }
    
    private static class ServerListener implements Runnable {
        private Socket socket;
        private MessageListener messageListener;
        
        public ServerListener(Socket socket, MessageListener messageListener) {
            this.socket = socket;
            this.messageListener = messageListener;
        }
        
        @Override
        public void run() {
            try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
                while (true) {
                    Message message = (Message) in.readObject();
                    messageListener.onMessageReceived(message);
                }
            } catch (IOException | ClassNotFoundException e) {
                messageListener.onError("Connection to server lost");
                System.exit(1);
            }
        }
    }
}
