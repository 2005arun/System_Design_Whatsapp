# WhatsApp Clone in Java

A simple WhatsApp-like chat application built with Java using Socket programming and Swing for the GUI.

## Features

- Real-time messaging between multiple clients
- Simple and intuitive GUI
- Username-based identification
- Timestamped messages
- Server broadcasts user join/leave notifications

## Prerequisites

- Java Development Kit (JDK) 8 or later
- A terminal or command prompt

## How to Run

1. **Compile the source code**:
   ```bash
   javac -d bin src/**/*.java
   ```

2. **Start the server**:
   ```bash
   java -cp bin server.ChatServer
   ```

3. **Start multiple clients** (in separate terminal windows):
   ```bash
   java -cp bin client.ChatClient
   ```
   - When prompted, enter a username for each client
   - Type messages in the input field and press Enter or click Send

## Project Structure

- `src/model/`: Contains data models (Message, User)
- `src/server/`: Server-side code (ChatServer, ClientHandler)
- `src/client/`: Client-side code (ChatClient, MessageListener)

## Notes

- The server runs on `localhost:12345` by default
- All messages are broadcast to all connected clients
- The application uses Java's built-in serialization for network communication

## Future Improvements

- Private messaging between users
- User authentication
- Message history
- File sharing
- Emoji support
- Read receipts
- Typing indicators
