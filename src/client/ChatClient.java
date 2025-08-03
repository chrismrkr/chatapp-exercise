package client;

import java.io.*;
import java.net.Socket;

public class ChatClient implements Runnable {
    private Socket socket;
    private DataInputStream is;
    private DataOutputStream os;
    private Thread chatMsgReaderThread;
    private boolean closed = false;

    public ChatClient(Socket socket) throws IOException {
        this.socket = socket;
        this.is = new DataInputStream(this.socket.getInputStream());
        this.os = new DataOutputStream(this.socket.getOutputStream());
    }

    public void connect(String userName) throws IOException {
        this.chatMsgReaderThread = new Thread(this);
        this.chatMsgReaderThread.start();
        this.changeName(userName);
    }


    public void changeName(String userName) {
        try {
            String msg = "name|" + userName;
            os.writeUTF(msg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendMessage(String msg) {
        try {
            os.writeUTF("message|" + msg);
        } catch (IOException e) {
            System.out.println("== 메세지 전송에 실패했습니다. ==");
            throw new RuntimeException(e);
        }
    }

    public void getAllUserName() {
        try {
            String msg = "users|";
            os.writeUTF(msg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void closeAll() {
        this.closed = true;
        try {
            System.in.close();
            chatMsgReaderThread.interrupt();
            os.close();
            is.close();
            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() { // 메세지 수신
        try {
            while (true) {
                String msg = is.readUTF();
                System.out.println(msg);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        } finally {
            this.closeAll();
        }
    }
}
