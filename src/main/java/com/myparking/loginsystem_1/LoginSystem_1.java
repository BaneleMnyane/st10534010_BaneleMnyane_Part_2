/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.myparking.loginsystem_1;
import java.util.Scanner; 
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
/**
 *
 * @author hp
 */
public class LoginSystem_1 {
    static Scanner input = new Scanner(System.in);
    

  

    // Check if username contains "_" and max 5 characters
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length()<= 5;
    }

    // Check if password has at least 8 chars, capital letter, number, special char
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // Check if cell phone number is valid (+27 followed by 9 digits)
    public static boolean checkCellPhoneNumber(String number) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, number);
    }
    
    public static boolean checkMessageID(String MessageID){
         return MessageID.length()==10;
    }

    
    public static String checkRecipientCell(String cell){
        if (!checkCellPhoneNumber(cell)){
            return "Cell number is not correct. Must have 10 chars and it musit start with +27.";
        }
        return "Cell number is correct.";
    }
    
    
    // Register user and validate username and password
    public static String registerUser(String username, String password) {
        if (!checkUserName(username)) {
            return "Username is not correct. Must have _ and max 5 chars.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correct. Must have 8+ chars, capital letter, number, and special char.";
        }
        return "Username and password successfully captured. User registered!";
    }
    public static boolean loginUser(String username, String password, String storedUsername, String storedPassword){
            return username.equals(storedUsername) && password.equals(storedPassword);
        }
    
    public static String returnLoginStatus(boolean status){
        if (status){
            return "Login successful! Welcome back!";
        }else{
            return "Username or password incorrect, please try again.";
        }
    }
    
    public static String generateMessageID(){
        long id = (long) (Math.random() * 9000000000L) + 1000000000L;
        return String.valueOf(id);
    }

    
    public static String createMessageHash(String messageId, String message){
        String idPrefix = messageId.substring(0, 2);

    String[] words = message.trim().split("\\s+");
    int wordCount = words.length;
    String firstWord = words[0];
    String lastWord = words.length > 1 ? words[words.length - 1] : "";

    String hash = idPrefix + ":" + wordCount + ":" + firstWord + lastWord;
    return hash.toUpperCase();
    }
    
    public static String checkMessageLength(String message){
        if (message.length()> 250){
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess +"; please reduce the size.";
        }
        return "Message ready to send.";
    }
    
    private static int totalMessageSent = 0;
    private static JSONArray storeMessage = new JSONArray();
    private static List<String[]> sentMessages = new ArrayList<>();
    
    public static int returnTotalMessages(){
        return totalMessageSent;
    }
    
    
    
    public static void sentMessage(String message, Scanner scanner){
     System.out.println("Please choose an option:");
    System.out.println("1. Send Message");
    System.out.println("2. Disregard Message");
    System.out.println("3. Store Message");
    System.out.print("Enter your choice (1-3): ");

    int choice = scanner.nextInt();

    switch (choice) {
        case 1 -> sendMessage(message);
        case 2 -> disregardMessage(scanner);
        case 3 -> {
        System.out.print("Enter message ID: ");
        String msgId = scanner.next();
        System.out.print("Enter recipient: ");
        String recipient = scanner.next();
        storeMessage(msgId, message, recipient);
    }
    default -> System.out.println("Invalid choice. Please enter 1, 2, or 3.");
    }
}

private static void sendMessage(String message) {
    System.out.println("Message sent successfully");
    totalMessageSent++;
}

private static void disregardMessage(Scanner scanner) {
    System.out.println("Press 0 to disregard the message");
    int confirm = scanner.nextInt();
    if (confirm == 0) {
        System.out.println("Message disregarded.");
    } else {
        System.out.println("Returning to menu...");
    }
}


      public static void storeMessage(String messageId, String message, String recipient){
           JSONObject messageObject = new JSONObject();
    messageObject.put("messageId", messageId);
    messageObject.put("message", message);
    messageObject.put("recipient", recipient);
    messageObject.put("timestamp", java.time.LocalDateTime.now().toString());

    storeMessage.add(messageObject); // use put() not append()
      

    // Write to JSON file
    try (FileWriter file = new FileWriter("messages.json")) {
        file.write(storeMessage.toString()); // remove the (4) argument
        System.out.println("Message successfully stored");
    } catch (IOException e) {
        System.out.println("Error storing message: " + e.getMessage());
    }
}
    
    public static  String printMessages(){
        if (sentMessages.isEmpty()){
            return "No message sent yet.";          
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== All Sent Message =====\n");
        for (String[] msg : sentMessages){
            sb.append("Message ID   :").append(msg[0]).append("\n");
            sb.append("Message Hash   :").append(msg[1]).append("\n");
            sb.append("Recipient   :").append(msg[2]).append("\n");
            sb.append("Message   :").append(msg[3]).append("\n");
            sb.append("-------------------\n");
        }
        return sb.toString();
    }
   
   
    public static void main(String[] args) {

        String storedUsername = "";
        String storedPassword = "";
        String cellPhone;

      
        // Loop until valid username
        String username;
        while (true) {
            System.out.print("Enter Username (must contain '_' and max 5 chars): ");
            username = input.nextLine();
            if (checkUserName(username)) break;
            System.out.println("Invalid username. Example: user_");
        }

        // Loop until valid password
        String password;
        while (true) {
            System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special char): ");
            password = input.nextLine();
            if (checkPasswordComplexity(password)) break;
            System.out.println("Invalid password. Example: Password1!");
        }

        // Register user
        String registerMessage = LoginSystem_1.registerUser(username, password);
        System.out.println(registerMessage);
        storedUsername = username;
        storedPassword = password;

        // Loop until valid cell phone
        while (true) {
            System.out.print("Enter Cell Phone (+27 followed by 9 digits): ");
            cellPhone = input.nextLine();
            if (checkCellPhoneNumber(cellPhone)) {
                System.out.println("Cell phone number successfully added.");
                break;
            }
            System.out.println("Invalid number. Must start with +27 and have 9 digits. Example: +27123456789");
        }

       
        System.out.println("\nLogin");

        String loginUser;
        String loginPass;
        boolean status;

        while (true) {
            System.out.print("Enter Username: ");
            loginUser = input.nextLine();

            System.out.print("Enter Password: ");
            loginPass = input.nextLine();

            status = LoginSystem_1.loginUser(loginUser, loginPass, storedUsername, storedPassword);

            System.out.println(LoginSystem_1.returnLoginStatus(status));

            if (status) break;// stop loop on successful login
        }
    
    
    System.out.println("\nWelcome to QuickChat. ");
    
    int numMessages = 0;
    while (true){
    System.out.print("How many messages do you wish to send? ");
    if (input.hasNextInt()){
        numMessages = input.nextInt();
        if (numMessages > 0){
            break;
        }
        }else{
        input.nextLine();
    }
    System.out.println("Please enter a valid number greater than 0.");
}
    
    int messageSentSoFar = 0;
    
    while (true){
        System.out.println("\n===== MENU =====");
        System.out.println("1. Send Message");
        System.out.println("2. Show Recently Sent Message");
        System.out.println("3. Quit");
        System.out.println("Choose an option: ");
        
        int menuChoice;
        if (input.hasNextInt()){
            menuChoice = input.nextInt();
            input.nextLine();
        }else{
            input.nextLine();
            System.out.println("Invalid choice. Please enter 1. 2. or 3.");
            continue;
        }
        
        switch (menuChoice){
            case 1 -> {
                if (messageSentSoFar >= numMessages){
                    System.out.println("You have reached your message limit of " + numMessages + ".");
                    break;
                }
                
                String message;
                while (true){
                    System.out.print("Enter your message (max 250 chars): ");
                    message = input.nextLine();
                    String lengthCheck = checkMessageLength(message);
                    if (lengthCheck.equals("Message ready to send." )){
                        System.out.println(lengthCheck);
                        break;
                    }
                    System.out.println(lengthCheck);
                     System.out.println("Please enter a message  of less than 250 characters");
                }
                sentMessage(message, input);
                messageSentSoFar++;
            }
            case 2 ->
                System.out.println("Coming Soon.");
            case 3 -> {
                System.out.println(printMessages());
                System.out.println("Total messages sent: " + returnTotalMessages());
                System.out.println("Goodbye!");
                return;
        }
        default ->
        System.out.println("Invalid choice. Please enter 1, 2, 3, or 3.");
    }

    
    }
    
    }
}

   

 