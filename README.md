# ChatSphere – Multithreaded TCP Chat Application

ChatSphere is a lightweight, real-time client-server chat application developed using **Core Java** and **TCP Socket Programming**.

The application allows multiple clients to connect to a central server and exchange messages in a shared chat room. It uses Java multithreading to handle multiple client connections concurrently.

The project demonstrates practical applications of Java networking, concurrency, object-oriented programming and input/output streams.

## Features

- TCP-based client-server communication.
- Multiple simultaneous client connections.
- Username-based chat sessions.
- Real-time group messaging.
- Message broadcasting to connected clients.
- Individual client handling using a thread pool.
- Thread-safe management of connected clients.
- Graceful client disconnection using `/quit`.
- Basic connection and I/O exception handling.

## Technology Stack

- **Language:** Java 21
- **Networking:** Java Socket API (`ServerSocket`, `Socket`)
- **Multithreading:** `ExecutorService`, `Thread`
- **Collections:** `ConcurrentHashMap`
- **I/O:** `BufferedReader`, `PrintWriter`
- **IDE:** Visual Studio Code

No external frameworks or libraries are required.

## Project Structure

```text
ChatSphere/
│
├── src/
│   ├── server/
│   │   ├── ChatServer.java
│   │   └── ClientHandler.java
│   │
│   └── client/
│       └── ChatClient.java
│
├── README.md
├── .gitignore
└── LICENSE
```

## How It Works

1. The server starts and listens for incoming connections on port `5000`.
2. A client establishes a TCP connection with the server.
3. Each connected client is assigned an independent handler task through an `ExecutorService`.
4. Clients enter a username and start exchanging messages.
5. Messages are broadcast to all connected clients.
6. A client can disconnect using `/quit`, without shutting down the server.

## Installation and Execution

### Prerequisites

- Java Development Kit (JDK) 21 or later.
- Visual Studio Code or any Java-compatible IDE.

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/ChatSphere.git
cd ChatSphere
```

### 2. Compile the source files

```bash
javac -d out src/server/*.java src/client/*.java
```

### 3. Start the server

Open a terminal and execute:

```bash
java -cp out server.ChatServer
```

The server will start listening on port `5000`.

### 4. Start a client

Open another terminal and execute:

```bash
java -cp out client.ChatClient
```

Enter a username when prompted.

### 5. Connect multiple clients

Open additional terminals and execute the client command again.

Each client can now exchange messages with other connected clients.

Use `/quit` to leave the chat.

## Architecture

```text
             Chat Client 1
                   |
             Chat Client 2
                   |
             Chat Client 3
                   |
                   v
            +-------------+
            | Chat Server |
            +-------------+
                   |
             ExecutorService
                   |
        +----------+----------+
        |          |          |
        v          v          v
     Handler 1  Handler 2  Handler 3
        |          |          |
        +----------+----------+
                   |
             Message Broadcast
```

## Core Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Socket Programming | TCP communication between clients and server |
| Multithreading | Concurrent client handling |
| Thread Pools | ExecutorService |
| Thread Safety | ConcurrentHashMap-based client collection |
| OOP | Separate classes for server, client and connection handling |
| I/O Streams | BufferedReader and PrintWriter |
| Exception Handling | IOException and connection management |

## Future Enhancements

The project is being developed incrementally. Planned improvements include:

- Private one-to-one messaging.
- Online user listing.
- Unique username validation.
- Message timestamps.
- Improved connection and shutdown management.
- JUnit-based testing.
- Persistent chat history.
- Improved security and authentication.

## Learning Outcomes

This project provides hands-on experience with Java networking, client-server architecture, concurrent programming, thread management and real-time communication.

It is intended as a practical exploration of how network-based applications manage multiple simultaneous connections using Core Java.

## Author

Developed as a Core Java portfolio project.

**Project:** ChatSphere – Multithreaded TCP Chat Application

**Language:** Java
