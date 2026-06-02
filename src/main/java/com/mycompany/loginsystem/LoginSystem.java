/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginsystem;
//these are my imports
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 *
 * @author Student
 */
public class LoginSystem {
     // Scanner - reads what user types from keyboard
    static Scanner input = new Scanner(System.in);

    // Checks if username is valid
    // Rules: Must contain "_" and be 5 characters or less
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Checks if password is strong enough
    // Rules: 8+ chars, 1 uppercase, 1 number, 1 special character
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // Checks if phone number is valid South African format
    // Format: +27 followed by 9 digits (like +27123456789)
    public static boolean checkCellPhoneNumber(String number) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, number);
    }

    // Validates username and password for registration
    public static String registerUser(String username, String password) {
        if (!checkUserName(username)) {
            return "Username is not correct. Must contain '_' and be 5 chars or less.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correct. Must have 8+ chars, 1 capital, 1 number, 1 special char.";
        }
        return "Username and password successfully captured. User registered!";
    }

    // Checks if login credentials match what was registered
    public static boolean loginUser(String username, String password, String storedUsername, String storedPassword) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // Returns a friendly login message
    public static String returnLoginStatus(boolean status) {
        if (status) {
            return "Login successful! Welcome back!";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Displays the QuickChat menu with 5 options
    public static void displayQuickChatMenu(String username, String userCell) {
        System.out.println("\nWelcome to QuickChat.");
        boolean inChatMenu = true;

        while (inChatMenu) {
            System.out.println("\nQUICKCHAT MENU");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Discard last message");
            System.out.println("4) Stored Messages");
            System.out.println("5) Quit");
            System.out.println("");
            System.out.print("Select an option (1-5): ");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    sendMessageMenu(username, userCell);
                    break;

                case "2":
                    // Show all recently sent messages
                    System.out.println(ChatSystem.getRecentlySentMessages());
                    break;

                case "3":
                    // Discard the last message sent
                    String discardResult = ChatSystem.discardLastMessage();
                    System.out.println(discardResult);
                    break;

                case "4":
                    // Stored Messages submenu
                    displayStoredMessagesMenu();
                    break;

                case "5":
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    inChatMenu = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Stored Messages submenu - options A to F
    private static void displayStoredMessagesMenu() {
        boolean inSubMenu = true;

        while (inSubMenu) {
            System.out.println("\nSTORED MESSAGES MENU");
            System.out.println("A) Display sender and recipient of all stored messages");
            System.out.println("B) Display the longest message");
            System.out.println("C) Search by Message ID");
            System.out.println("D) Search messages by recipient");
            System.out.println("E) Delete a message using message hash");
            System.out.println("F) Display full report of all stored messages");
            System.out.println("G) Back to main menu");
            System.out.println("");
            System.out.print("Select an option (A-G): ");

            String choice = input.nextLine().trim().toUpperCase();

            switch (choice) {
                case "A":
                    // Display sender and recipient of all stored messages
                    System.out.println(ChatSystem.displaySendersAndRecipients());
                    break;

                case "B":
                    // Display the longest message
                    System.out.println(ChatSystem.displayLongestMessage());
                    break;

                case "C":
                    // Search by Message ID
                    System.out.print("Enter Message ID to search: ");
                    String searchID = input.nextLine().trim();
                    System.out.println(ChatSystem.searchByMessageID(searchID));
                    break;

                case "D":
                    // Search messages by recipient
                    System.out.print("Enter recipient username to search: ");
                    String searchRecipient = input.nextLine().trim();
                    System.out.println(ChatSystem.searchByRecipient(searchRecipient));
                    break;

                case "E":
                    // Delete a message using message hash
                    System.out.print("Enter message hash to delete: ");
                    String hash = input.nextLine().trim();
                    System.out.println(ChatSystem.deleteByMessageHash(hash));
                    break;

                case "F":
                    // Full report of all stored messages
                    System.out.println(ChatSystem.displayFullReport());
                    break;

                case "G":
                    inSubMenu = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Menu for sending messages
    private static void sendMessageMenu(String sender, String senderCell) {
        System.out.println("\n--- SEND MESSAGE ---");

        System.out.print("How many messages do you want to send? ");
        int numMessages = 0;
        try {
            numMessages = Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        if (numMessages <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }

        for (int i = 1; i <= numMessages; i++) {
            System.out.println("\n--- MESSAGE " + i + " ---");

            System.out.print("Enter recipient username: ");
            String recipientUsername = input.nextLine();

            System.out.print("Enter recipient cell phone (+27XXXXXXXXX): ");
            String recipientCell = input.nextLine();

            if (!checkCellPhoneNumber(recipientCell)) {
                System.out.println("Error: Invalid cell phone format. Must be (+27) followed by 9 digits.");
                i--;
                continue;
            }

            System.out.print("Enter your message (max 250 words): ");
            String messageContent = input.nextLine();

            int wordCount = countWords(messageContent);
            int charCount = messageContent.length();

            if (wordCount > 250) {
                System.out.println("Error: Message must not exceed 250 words.");
                System.out.println("Current message: " + charCount + " characters, " + wordCount + " words");
                System.out.println("Please reduce your number of words.");
                i--;
                continue;
            }

            String result = ChatSystem.sendMessage(sender, senderCell, recipientUsername, recipientCell, messageContent);
            System.out.println(result);
        }
    }

    private static int countWords(String message) {
        if (message == null || message.trim().isEmpty()) {
            return 0;
        }
        String[] words = message.trim().split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
    
   String storedUsername = "";
        String storedPassword = "";
        String storedCellPhone = "";
        String cellPhone;

        // === REGISTRATION PHASE ===
        System.out.println("CHAT APP REGISTRATION \n");

        String username;
        while (true) {
            System.out.print("Enter Username (must contain '_' and max 5 chars): ");
            username = input.nextLine();
            if (checkUserName(username)) break;
            System.out.println("Invalid username. Example: user_");
        }

        String password;
        while (true) {
            System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special char): ");
            password = input.nextLine();
            if (checkPasswordComplexity(password)) break;
            System.out.println("Invalid password. Example: Password1!");
        }

        String registerMessage = LoginSystem.registerUser(username, password);
        System.out.println(registerMessage);
        storedUsername = username;
        storedPassword = password;

        while (true) {
            System.out.print("Enter Cell Phone (+27 followed by 9 digits): ");
            cellPhone = input.nextLine();
            if (checkCellPhoneNumber(cellPhone)) {
                System.out.println("Cell phone number successfully added.");
                storedCellPhone = cellPhone;
                break;
            }
            System.out.println("Invalid number. Must start with +27 and have 9 digits. Example: +27123456789");
        }

        //  LOGIN PHASE 
        System.out.println("\nCHAT APP LOGIN \n");
        String loginUser;
        String loginPass;
        boolean status;

        while (true) {
            System.out.print("Enter Username: ");
            loginUser = input.nextLine();
            System.out.print("Enter Password: ");
            loginPass = input.nextLine();
            status = LoginSystem.loginUser(loginUser, loginPass, storedUsername, storedPassword);
            System.out.println(LoginSystem.returnLoginStatus(status));
            if (status) break;
        }

        if (status) {
            displayQuickChatMenu(loginUser, storedCellPhone);
        }
    }
}


// MESSAGE CLASS
class Message {

    private String messageID;
    private String sender;
    private String recipientUsername;
    private String content;
    private String recipientCell;
    private String senderCell;
    private String timestamp;
    private static int totalMessages = 0;

    public Message(String sender, String recipientUsername, String content, String recipientCell, String senderCell) {
        this.messageID = generateMessageID();
        this.sender = sender;
        this.recipientUsername = recipientUsername;
        this.content = content;
        this.recipientCell = recipientCell;
        this.senderCell = senderCell;
        this.timestamp = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
    }

    // Validates message ID format
    public boolean checkMessageID() {
        return messageID != null && !messageID.isEmpty() && messageID.length() <= 20;
    }

    // Validates recipient cell phone format
    public boolean checkRecipientCell() {
        String regex = "^\\+27\\d{9}$";
        return recipientCell.matches(regex);
    }

    // Creates a security hash of the message
    // Format: First 2 digits of message ID . message number : first word : last word (uppercase)
    public String createMessageHash() {
        try {
            String firstTwoDigits = "";
            for (int i = 0; i < messageID.length() && firstTwoDigits.length() < 2; i++) {
                if (Character.isDigit(messageID.charAt(i))) {
                    firstTwoDigits += messageID.charAt(i);
                }
            }

            int messageNumber = Message.returnTotalMessages();

            String[] words = content.trim().split("\\s+");
            String firstWord = words.length > 0 ? words[0] : "UNKNOWN";
            String lastWord = words.length > 0 ? words[words.length - 1] : "UNKNOWN";

            String hash = firstTwoDigits + "." + messageNumber + ":" + firstWord.toUpperCase() + ":" + lastWord.toUpperCase();
            return hash;
        } catch (Exception e) {
            return "HASH_ERROR";
        }
    }

    // Formats message as readable string
    public String printMessages() {
        return "\n--- Message Details ---\n" +
               "Message ID: " + messageID + "\n" +
               "From: " + sender + " (" + senderCell + ")\n" +
               "To: " + recipientUsername + " (" + recipientCell + ")\n" +
               "Message: " + content + "\n" +
               "Hash: " + createMessageHash() + "\n" +
               "Time: " + timestamp;
    }

    public static int returnTotalMessages() {
        return totalMessages;
    }

    public static void incrementTotalMessages() {
        totalMessages++;
    }

    // Saves message to JSON file
    public void storeMessage() {
        try (java.io.FileWriter file = new java.io.FileWriter("messages.json", true)) {
            String json = String.format(
                "{\"messageID\":\"%s\",\"sender\":\"%s\",\"recipient\":\"%s\",\"content\":\"%s\",\"recipientCell\":\"%s\",\"timestamp\":\"%s\"}\n",
                messageID, sender, recipientUsername, content.replace("\"", "\\\""), recipientCell, timestamp
            );
            file.write(json);
        } catch (Exception e) {
            System.out.println("Error saving message: " + e.getMessage());
        }
    }

    private String generateMessageID() {
        return "MSG_" + String.format("%06d", new Random().nextInt(1000000));
    }

    // GETTERS
    public String getMessageID() { return messageID; }
    public String getContent() { return content; }
    public String getRecipientCell() { return recipientCell; }
    public String getSenderCell() { return senderCell; }
    public String getSender() { return sender; }
    public String getRecipientUsername() { return recipientUsername; }
    public String getTimestamp() { return timestamp; }
}


// CHATSYSTEM CLASS - Manages all messaging operations
class ChatSystem {

    
    // THE 5 ARRAYS
  

    // 1. All successfully sent messages
    private static ArrayList<Message> sentMessages = new ArrayList<>();

    // 2. All messages that were discarded
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();

    // 3. All stored messages (mirrors sentMessages; used for menu options A-F)
    private static ArrayList<Message> storedMessages = new ArrayList<>();

    // 4. All message hashes (one per sent message)
    private static ArrayList<String> messageHashes = new ArrayList<>();

    // 5. All message IDs (one per sent message)
    private static ArrayList<String> messageIDs = new ArrayList<>();

    
    // SEND MESSAGE
  
    public static String sendMessage(String sender, String senderCell, String recipientUsername, String recipientCell, String content) {

        if (content == null || content.isEmpty()) {
            return "Error: Message cannot be empty.";
        }

        int wordCount = countWords(content);
        if (wordCount > 250) {
            return "Error: Message must not exceed 250 words. Current: " + content.length() + " characters, " + wordCount + " words. Please reduce your number of words.";
        }

        Message msg = new Message(sender, recipientUsername, content, recipientCell, senderCell);

        if (!msg.checkMessageID()) {
            return "Error: Invalid message ID.";
        }

        if (!msg.checkRecipientCell()) {
            return "Error: Invalid recipient cell phone number format. Must be (+27) followed by 9 digits";
        }

        // All checks passed — populate all arrays
        sentMessages.add(msg);
        storedMessages.add(msg);
        messageHashes.add(msg.createMessageHash());
        messageIDs.add(msg.getMessageID());

        Message.incrementTotalMessages();
        msg.storeMessage();

        System.out.println(msg.printMessages());
        return "Message successfully sent";
    }

  
    // DISCARD LAST MESSAGE
    // Removes from sentMessages + storedMessages, adds to disregardedMessages
   
    public static String discardLastMessage() {
        if (sentMessages.isEmpty()) {
            return "Error: No messages to discard.";
        }

        // Get last sent message
        Message lastMessage = sentMessages.get(sentMessages.size() - 1);

        System.out.println("\n--- DISCARDING MESSAGE ---");
        System.out.println("Message ID: " + lastMessage.getMessageID());
        System.out.println("From: " + lastMessage.getSender());
        System.out.println("Content: " + lastMessage.getContent());
        System.out.println("");

        // Remove from sentMessages
        sentMessages.remove(sentMessages.size() - 1);

        // Remove from storedMessages
        storedMessages.remove(lastMessage);

        // Remove its hash and ID from the arrays
        messageHashes.remove(lastMessage.createMessageHash());
        messageIDs.remove(lastMessage.getMessageID());

        // Add to disregardedMessages
        disregardedMessages.add(lastMessage);

        return "Message successfully discarded";
    }


    // SHOW RECENTLY SENT MESSAGES (Menu option 2)
  
    public static String getRecentlySentMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n YOUR RECENTLY SENT MESSAGES \n");
        for (Message m : sentMessages) {
            sb.append(m.printMessages()).append("\n");
        }
        return sb.toString();
    }

   
    // STORED MESSAGES MENU - OPTIONS A to F
   

    // A. Display sender and recipient of all stored messages
    public static String displaySendersAndRecipients() {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n--- SENDERS AND RECIPIENTS ---\n");
        int count = 1;
        for (Message m : storedMessages) {
            sb.append(count++).append(". ")
              .append("From: ").append(m.getSender())
              .append(" | To: ").append(m.getRecipientUsername())
              .append("\n");
        }
        return sb.toString();
    }

    // B. Display the longest message
    public static String displayLongestMessage() {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        Message longest = storedMessages.get(0);
        for (Message m : storedMessages) {
            if (m.getContent().length() > longest.getContent().length()) {
                longest = m;
            }
        }

        return "\n--- LONGEST MESSAGE ---\n" +
               "Message ID: " + longest.getMessageID() + "\n" +
               "From: " + longest.getSender() + "\n" +
               "To: " + longest.getRecipientUsername() + "\n" +
               "Message: " + longest.getContent() + "\n" +
               "Length: " + longest.getContent().length() + " characters";
    }

    // C. Search by Message ID — display recipient and message
    public static String searchByMessageID(String searchID) {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        for (Message m : storedMessages) {
            if (m.getMessageID().equalsIgnoreCase(searchID)) {
                return "\n--- MESSAGE FOUND ---\n" +
                       "Message ID: " + m.getMessageID() + "\n" +
                       "Recipient: " + m.getRecipientUsername() + " (" + m.getRecipientCell() + ")\n" +
                       "Message: " + m.getContent();
            }
        }

        return "No message found with ID: " + searchID;
    }

    // D. Search all messages stored for a particular recipient
    public static String searchByRecipient(String recipientUsername) {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        StringBuilder sb = new StringBuilder();
        boolean found = false;

        for (Message m : storedMessages) {
            if (m.getRecipientUsername().equalsIgnoreCase(recipientUsername)) {
                sb.append(m.printMessages()).append("\n");
                found = true;
            }
        }

        if (!found) {
            return "No messages found for recipient: " + recipientUsername;
        }

        return "\n--- MESSAGES FOR " + recipientUsername.toUpperCase() + " ---\n" + sb.toString();
    }

    // E. Delete a message using its message hash
    public static String deleteByMessageHash(String hash) {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        for (int i = 0; i < storedMessages.size(); i++) {
            Message m = storedMessages.get(i);
            if (m.createMessageHash().equalsIgnoreCase(hash)) {
                // Remove from all arrays
                storedMessages.remove(i);
                sentMessages.remove(m);
                messageHashes.remove(hash);
                messageIDs.remove(m.getMessageID());

                // Add to disregarded
                disregardedMessages.add(m);

                // Rewrite JSON file without this message
                saveAllMessages();

                return "Message with hash \"" + hash + "\" successfully deleted.";
            }
        }

        return "No message found with hash: " + hash;
    }

    // F. Display full report of all stored messages
    public static String displayFullReport() {
        if (storedMessages.isEmpty()) {
            return "No stored messages.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n FULL MESSAGE REPORT \n");
        sb.append("Total stored messages: ").append(storedMessages.size()).append("\n");
        sb.append("Total disregarded messages: ").append(disregardedMessages.size()).append("\n");
        sb.append("\n");

        int count = 1;
        for (Message m : storedMessages) {
            sb.append("\nMessage ").append(count++).append(":\n");
            sb.append(m.printMessages()).append("\n");
        }

        sb.append("\n\n");
        sb.append("Message IDs: ").append(messageIDs).append("\n");
        sb.append("Message Hashes: ").append(messageHashes).append("\n");

        return sb.toString();
    }

 
    // SAVE ALL MESSAGES TO JSON FILE
    
    public static String saveAllMessages() {
        try {
            java.io.FileWriter file = new java.io.FileWriter("messages.json", false);

            for (Message msg : storedMessages) {
                String json = String.format(
                    "{\"messageID\":\"%s\",\"sender\":\"%s\",\"recipient\":\"%s\",\"content\":\"%s\",\"recipientCell\":\"%s\",\"timestamp\":\"%s\"}\n",
                    msg.getMessageID(),
                    msg.getSender(),
                    msg.getRecipientUsername(),
                    msg.getContent().replace("\"", "\\\""),
                    msg.getRecipientCell(),
                    msg.getTimestamp()
                );
                file.write(json);
            }

            file.close();
            return "Messages successfully saved.";

        } catch (Exception e) {
            return "Error saving messages: " + e.getMessage();
        }
    }

  
    // HELPERS
  
    private static int countWords(String message) {
        if (message == null || message.trim().isEmpty()) {
            return 0;
        }
        String[] words = message.trim().split("\\s+");
        return words.length;
    }

    public static int returnPhoneMessages(String cell) {
        int count = 0;
        for (Message m : sentMessages) {
            if (m.getRecipientCell().equals(cell) || m.getSenderCell().equals(cell)) {
                count++;
            }
        }
        return count;
    }

    public static int returnTotalMessages() {
        return Message.returnTotalMessages();
    }
}


    
