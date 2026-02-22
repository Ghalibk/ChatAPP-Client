# ChatAPP Client

## Description

This project is the **JavaFX client application** for ChatAPP.  
It provides a graphical user interface that allows users to connect to the ChatAPP server, join the chat, send messages, and receive messages in real time.

The client communicates with the server over TCP using a simple text-based protocol.

---

## Features

- JavaFX graphical user interface
- Connect to server using address and port
- Username-based login
- Read-only (anonymous) mode
- Real-time message display
- Periodic polling of incoming messages
- Graceful disconnect from server

---

## Build

Build the project using Maven:

mvn clean package

---

## Running the Client

The ChatAPP client is packaged as a **native application** using JavaFX tooling.

Releases will be provided for:
- **macOS**
- **Windows**

Each release includes the required Java runtime and JavaFX libraries.  
End users can launch the application directly without additional setup.

---

## Client Workflow

1. Launch the ChatAPP client application
2. Enter:
    - Server address
    - Server port
    - Username (leave empty for read-only mode)
3. Click **Connect**
4. Join the chat room
5. Send and receive messages
6. Leave the chat using the **Leave** button

---

## Connection Protocol

When connecting, the client sends one of the following messages to the server:

Normal user:
username:your_name

Read-only user:
readonly:

---

## Chat Behavior

- Messages typed by the user are sent to the server
- Incoming messages are displayed in the message list
- Join and leave notifications are displayed automatically
- The number of online users is updated dynamically

---

## Project Entry Point

Main JavaFX application class:

ma.aui.ghali.App

---

## Architecture Overview

- App  
  JavaFX application entry point

- AppController  
  Handles connection screen logic

- ChatRoomController  
  Manages chat UI and message polling

- ServerConnection  
  Manages TCP communication with the server in a background thread

- ConnectionInfo  
  Stores server address, port, and username

---

## Build & Packaging

- JavaFX application built with Maven
- Packaged using **jlink** and **jpackage**
- Platform-specific builds for macOS and Windows

---

## Requirements (for development)

- Java 25
- Maven 3.9+
- JavaFX 25
- UTF-8 encoding

---

## Notes

- Communication is TCP stream-based
- Client polls incoming messages every 100ms
- No authentication or encryption
- Intended for educational use

---

## Author

Ghali Benkirane  
Al Akhawayn University in Ifrane (AUI)