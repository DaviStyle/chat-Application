# Java Multithreaded Chat Application

A simple client-server chat application built with Java Socket Programming. The application allows multiple clients to connect to a central server, send messages, and receive messages broadcast by the server.

The project explores Java networking, TCP communication, multithreading, and input/output streams.

## Features

- **Client-server architecture:** A central server accepts incoming client connections.
- **TCP socket communication:** Uses Java's `ServerSocket` and `Socket` classes to establish network connections.
- **Multiple clients:** The server accepts connections from multiple clients.
- **Multithreading:** Each connected client is handled by a separate `ClientHandler` thread.
- **Message broadcasting:** Messages received by the server are broadcast to all connected clients.
- **Automatic client identification:** Each connection is assigned a name, such as `User-1`, `User-2`, and so on.

## Technologies Used

- Java
- Java Socket Programming
- TCP/IP
- Multithreading
- Java I/O Streams

## Project Structure

```text
chatApplication/
├── ChatClient.java
├── ChatServer.java
└── ClientHandler.java
```

### Main Components

**1. ChatServer.java**

The server is the central communication point of the application.

Responsibilities:
- Starts a server on port `1234`.
- Listens for incoming client connections.
- Accepts new connections.
- Creates a `ClientHandler` for each connected client.
- Broadcasts received messages to connected clients.

**2. ChatClient.java**

The client application connects to the server using a TCP socket.

Responsibilities:
- Establishes a connection to `localhost` on port `1234`.
- Reads messages from the server.
- Uses a separate thread to receive messages.
- Allows the user to send messages through the terminal.

**3. ClientHandler.java**

This class extends Java's `Thread` class and manages communication with an individual client.

Responsibilities:
- Assigns a unique sequential username to each connection.
- Creates input and output streams for communication.
- Continuously listens for incoming messages.
- Sends received messages to the server's broadcast method.
- Sends messages to the connected client.

## How Communication Works

1. The server starts and listens on port `1234`.
2. A client connects to the server.
3. The server creates a new `ClientHandler` thread for that connection.
4. The client can send messages through its output stream.
5. The corresponding handler reads the incoming message.
6. The server broadcasts the message to connected clients.
7. Each client receives messages through its receiving thread.

## Getting Started

### Requirements

- Java Development Kit (JDK) installed.
- A terminal or command-line interface.
- Any Java-compatible code editor (optional).

Check your Java installation:

```bash
java -version
javac -version
```

### Compilation

From the directory containing the `src` folder, compile the application:

```bash
javac -d out src/chatApplication/*.java
```

### Running the Server

Start the server first:

```bash
java -cp out chatApplication.ChatServer
```

The server should display:

```text
Chat Server Started...
```

### Running the Clients

Open another terminal and start a client:

```bash
java -cp out chatApplication.ChatClient
```

Open additional terminals and run the same command to connect more clients.

Once connected, type a message and press Enter. The server broadcasts the message to the connected clients.

## Current Limitations

This is a learning project demonstrating basic socket communication and multithreading. The current implementation has some limitations:

- The server currently listens on localhost through the client's hardcoded connection address.
- Messages are not stored in a database.
- There is no user authentication.
- Communication is not encrypted.
- Client disconnection and resource cleanup need further improvement.
- The shared client collection does not yet implement thread-safe access.

## Future Improvements

- Support connections between computers over a local network or the internet.
- Implement graceful client disconnection.
- Improve thread safety when managing connected clients.
- Add private messaging.
- Introduce user authentication.
- Add a graphical user interface.
- Implement persistent message storage.

## Learning Objectives

This project provided practical experience with:

- Java TCP socket programming.
- Client-server communication.
- Creating and managing threads.
- Reading and writing data through I/O streams.
- Handling multiple client connections.
- Understanding message broadcasting in a networked application.

## Author

Developed as an independent Java programming project.

