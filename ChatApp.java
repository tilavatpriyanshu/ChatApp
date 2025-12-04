import java.util.*;

class User {
    int id;
    String username;

    User(int id, String username) {
        this.id = id;
        this.username = username;
    }
}

class Message {
    String fromUser;
    String toUser;
    String encryptedText;

    Message(String fromUser, String toUser, String encryptedText) {
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.encryptedText = encryptedText;
    }
}

class ChatApp {
    
    // ============ ENCRYPTION =============
    public static String encrypt(String text, int key) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) ((ch - 'a' + key) % 26 + 'a');
            } else if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ((ch - 'A' + key) % 26 + 'A');
            }
            result += ch;
        }
        return result;
    }

    // ============ DECRYPTION =============
    public static String decrypt(String text, int key) {
        return encrypt(text, 26 - key);
    }

    // ============ BAD WORD FILTER =========
    public static String filterBadWords(String msg, String[] badWords) {
        String[] parts = msg.split(" ");

        for (int i = 0; i < parts.length; i++) {
            for (int j = 0; j < badWords.length; j++) {
                if (parts[i].equalsIgnoreCase(badWords[j])) {
                    parts[i] = "***";
                }
            }
        }

        String result = "";
        for (int i = 0; i < parts.length; i++) {
            result += parts[i];
            if (i != parts.length - 1) result += " ";
        }
        return result;
    }

    // ======================================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Users
        User u1 = new User(1, "User1");
        User u2 = new User(2, "User2");
        User[] users = {u1, u2};

        // Bad words
        String[] badWords = {"idiot", "noob", "fool", "shit"};

        // Messages array
        Message[] messages = new Message[100];
        int messageCount = 0;

        while (true) {
            System.out.println("\n====== ENCRYPTED CHAT APP ======");
            System.out.println("1. Send Message");
            System.out.println("2. View Inbox");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                // SEND MESSAGE
                System.out.print("From user (1 or 2): ");
                int from = sc.nextInt();

                System.out.print("To user (1 or 2): ");
                int to = sc.nextInt();
                sc.nextLine(); // consume newline

                if (from == to) {
                    System.out.println("Cannot send to same user!");
                    continue;
                }

                System.out.print("Enter message: ");
                String msg = sc.nextLine();

                // Filter
                msg = filterBadWords(msg, badWords);

                // Encrypt
                String encrypted = encrypt(msg, 3);

                // Store
                messages[messageCount] = new Message(
                        users[from - 1].username,
                        users[to - 1].username,
                        encrypted
                );
                messageCount++;

                System.out.println("Message sent (Encrypted): " + encrypted);
            }

            else if (ch == 2) {
                // VIEW INBOX
                System.out.print("View inbox for (1 or 2): ");
                int uid = sc.nextInt();

                String uname = users[uid - 1].username;
                System.out.println("\n---- Inbox of " + uname + " ----");

                boolean found = false;

                for (int i = 0; i < messageCount; i++) {
                    Message m = messages[i];

                    if (m.toUser.equals(uname)) {
                        found = true;
                        String decrypted = decrypt(m.encryptedText, 3);

                        System.out.println("From: " + m.fromUser);
                        System.out.println("Message: " + decrypted);
                        System.out.println("--------------------------");
                    }
                }

                if (!found) {
                    System.out.println("No messages found.");
                }
            }

            else if (ch == 3) {
                System.out.println("Exiting... Bye!");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
