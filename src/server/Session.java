package server;

import java.io.*;
import java.net.Socket;

public class Session implements Runnable {
    private final Socket connection;
    private final SessionManager sessionManager;
    private Thread workingThread;
    private final DataInputStream dis;
    private final DataOutputStream dos;
    public Session(Socket connection, SessionManager sessionManager) throws IOException {
        this.connection = connection;
        this.sessionManager = sessionManager;
        this.dis = new DataInputStream(this.connection.getInputStream());
        this.dos = new DataOutputStream(this.connection.getOutputStream());
    }

    public void start() {
        this.workingThread = new Thread(this);
        this.workingThread.start();
    }

    public void sendMessage(String message) {
        try {
            dos.writeUTF(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        while(true) {
            try {
                String string = dis.readUTF();
                String[] split = string.split("\\|");
                String command = split[0].trim();
                switch (command) {
                    case "name":
                        String name = split[1].trim();
                        sessionManager.setUserName(name, this);
                        break;
                    case "message":
                        String msg = split[1].trim();
                        sessionManager.broadcast(msg);
                        break;
                    case "users":
                        String userNames = sessionManager.findAllUserNames();
                        sessionManager.sendMessage(userNames, this);
                        break;
                    default:
                        continue;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
