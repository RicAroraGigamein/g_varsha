class ChatLog {
    private StringBuffer log = new StringBuffer();

    public void appendMessage(String message) {
        log.append(message).append("\n");
    }

    public String getLog() {
        return log.toString();
    }
}

public class ChatServer {
    public static void main(String[] args) {
        ChatLog chatLog = new ChatLog();

        Thread user1 = new Thread(() -> chatLog.appendMessage("User1: Hello!"));
        Thread user2 = new Thread(() -> chatLog.appendMessage("User2: Hi there!"));

        user1.start();
        user2.start();
    }
}
