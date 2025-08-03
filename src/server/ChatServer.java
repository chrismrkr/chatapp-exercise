package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ChatServer {
    private static final SessionManager sessionManager = new SessionManager();

    public static void main(String[] args) throws IOException {
        try(ServerSocket chatServer = new ServerSocket(8080);) {
            while(true) {
                startServer(chatServer);
            }
        }
    }

    private static void startServer(ServerSocket chatServer) {
        try {
            Socket socket = chatServer.accept();
            Session session = new Session(socket, sessionManager);
            sessionManager.addSession(session);
            session.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
