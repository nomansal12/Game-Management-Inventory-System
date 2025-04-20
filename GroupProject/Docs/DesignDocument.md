# Design Document

**Author**: Theophilus Bassaw

## 1 Design Considerations

### 1.1 Assumptions
The software is only meant for Game Store Inventory Management. Use outside that is not supported. The server component has to be deployed on supported hardware that is publicy exposable so that clients can interact with it. The clients are the Android devices that will interact with the system. Thus, it is expected to download the client app that will allow interaction with the system.

### 1.2 Constraints
No constraints at this time.

### 1.3 System Environment
The server will run on a virtual private server (vps) from any of the popular cloud providers for reliability. The database software that the server will interact with will run on the same vps. Client devices are Android devices running at minimum Android 11. The system environment requires Java 21 LTS.

## 2 Architectural Design

### 2.1 Component Diagram
![component-diagram](../Design-Team/component-diagram.png)

The Inventory Management Server is the main brain for the system and handles all operations. Any CRUD operations is handled on the server. The database is used for persistance as it is not possible to keep all data in memory. If a server failure were to happen all data will be lost thus it has to be persisted in some kind of database. The clients are any device that can run the app needed to interact with the server. The app depending on the type of user will allow certain actions to be performed on the server.

### 2.2 Deployment Diagram
![component-diagram](../Design-Team/component-diagram.png)
Both server and database component will be deployed on the same hardware to avoid complexity. Only the server component will be publicy exposable as that is the only component the client app knows how to interact with.

## 3 Low-Level Design

### 3.1 Class Diagram
![class-diagram](https://github.com/user-attachments/assets/c322db5c-805d-4fb3-9ec0-91a0cc228b88)

### 3.2 Other Diagrams
![state-machine](../Design-Team/state-machine.png)
The state diagram shows CRUD actions that a user may do when interacting with the app. It shows how the app will send a request to the server, and the server will then do a database operation depending on the request recieved. It will then send a reply back to the app to let it know the operation is complete.

## 4 User Interface Design
*For GUI-based systems, this section should provide the specific format/layout of the user interface of the system (e.g., in the form of graphical mockups).*

