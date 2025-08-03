package client;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class ChatClientMain {
    private static final int chatServerPort = 8080;
    private static ChatClient client = null;

    public static void main(String[] args) throws IOException {
        System.out.println("== 채팅 클라이언트를 실행하였습니다. ==");
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("== 명령을 입력하세요. ");
            String line = scanner.nextLine();
            String[] split = line.split("\\|");
            String command = split[0].trim();
            if(command.equals("/join")) { // 입장
                if(client != null) {
                    System.out.println("== 이미 입장 완료된 클라이언트 입니다. ==");
                    continue;
                }
                String name = split[1].trim();
                connect(name);
            }
            else if(command.equals("/message")) { // 메세지 전송
                String msg = split[1].trim();
                if(client == null) {
                    System.out.println("== 채팅 서버에 입장하지 않았습니다. 채팅 서버에 먼저 입장해주세요. ==");
                    continue;
                }
                client.sendMessage(msg);
            }
            else if(command.equals("/change")) { // 이름 변경
                String name = split[1].trim();
                if(client == null) {
                    System.out.println("== 채팅 서버에 입장하지 않았습니다. 채팅 서버에 먼저 입장해주세요. ==");
                    continue;
                }
                client.changeName(name);
            }
            else if(command.equals("/users")) { // 채팅 서버 접속 중인 모든 사용자 조회
                if(client == null) {
                    System.out.println("== 채팅 서버에 입장하지 않았습니다. 채팅 서버에 먼저 입장해주세요. ==");
                    continue;
                }
                client.getAllUserName();
            }
            else if(command.equals("/exit")) { // 채팅 서버 접속 종료
                client.closeAll();
                return;
            }
            else {
                System.out.println("잘못된 채팅 명령어입니다.");
            }
        }
    }

    private static void connect(String name) {
        Socket connection = null;
        try {
            connection = new Socket("localhost", chatServerPort);
            client = new ChatClient(connection);
            client.connect(name);
        } catch (IOException e) {

        }
    }
}
