/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part2poe;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Part2POE {
    // Simulated login status (Requirement 1: must be logged in successfully)
    //private static final boolean isLoggedIn = true;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Login auth = new Login();

        // Displaying your Student ID and Name as requested
        System.out.println("ST10494950"); 
        
        System.out.print("Enter Username: "); // Changed "Ronaldo:" to "Enter Username:" for clarity
        String user = scanner.nextLine();
        
        System.out.print("Enter Password: ");
        String pass = scanner.nextLine();
        
        System.out.print("Enter Cell Phone (e.g., +27...): ");
        String cell = scanner.nextLine();

        // FIX: Added the method name 'registerUser' here
        String regMessage = auth.registerUser(user, pass, cell); 
        System.out.println("\n" + regMessage);

        // 2. Only proceed to Login if registration was successful
        if (regMessage.equals("Username and Password successfully captured.")) {
            System.out.println("\n--- USER LOGIN ---");
            System.out.print("Enter Username: ");
            String loginUser = scanner.nextLine();
            
            System.out.print("Enter Password: ");
            String loginPass = scanner.nextLine();

            boolean loginSuccess = auth.loginUser(loginUser, loginPass);
            System.out.println(auth.returnLoginStatus(loginSuccess));
        }
        // 2. Display welcome message
    
            // 2. Display welcome message
            System.out.println("Welcome to QuickChat.");
            
            // 5. Users define how many messages they wish to enter when the application starts
            // Fixed: Added safety validation loop so the program doesn't crash if letters are typed
            int maxMessages = 0;
            while (true) {
                
                    System.out.print("Enter the number of messages you wish to capture: ");
                    maxMessages = Integer.parseInt(scanner.nextLine());
                    if (maxMessages > 0) {
                        break;
                    }
                    System.out.println("Please enter a number greater than 0.");
                
                    System.out.println("Invalid input. Please enter a valid number.");
                
            }
            
            Messages messageManager = new Messages();
            boolean running = true;
            
            // 4. The application should run until the user selects 'quit' to exit
            while (running) {
                // 3. Numeric Menu
                System.out.println("\n--- MENU ---");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                System.out.print("Choose an option: ");
                
                int choice = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        // Fixed logical error: Check allocation limit BEFORE starting a message capture session.
                        // Also fixed typo from returnTotalMessagess() to returnTotalMessages()
                        if (messageManager.returnTotalMessages() >= maxMessages) {
                            System.out.println("\nAccess Denied: You have reached your maximum message limit of " + maxMessages);
                            break; // Breaks out of switch, returns to Main Menu
                        }
                        
                        // Displaying progressive counts nicely
                        int currentCount = messageManager.returnTotalMessages() + 1;
                        System.out.println("\n--- Capturing Message " + currentCount + " of " + maxMessages + " ---");
                        
                        // Setup automatic variables
                        int msgId = messageManager.generateMessageID();
                        
                        // Recipient Capture & Validation
                        String recipient = "";
                      
                            System.out.print("Enter Recipient Cell Number: ");
                            recipient = scanner.nextLine();
                            String validation = messageManager.checkRecipientCell(recipient);
                            
                            if (validation.equals("Cell phone number successfully captured.")) {
                                break;
                            } else {
                                System.out.println(validation);
                            }
                        
                       
                        // Message text Capture & Validation
                        String text = "";
                        while (true) {
                            System.out.print("Enter Message (Max 250 characters): ");
                            text = scanner.nextLine();
                            String msgValidation = messageManager.validateMessageLength(text);
                            
                            if (msgValidation.startsWith("Message ready to send")) {
                                // Fixed: Removed the premature "Message sent" print statement here
                                break;
                            } else {
                                // Fixed: Prints the dynamic error returned from your method instead of hardcoding
                                System.out.println(msgValidation);
                            }
                        }
                        
                        // Generate hash
                        String hash = messageManager.createMessageHash(msgId, currentCount, text);
                        
                        // Handle sending workflow options
                        System.out.println("\nOptions:");
                        System.out.println("1 - Send Message");
                        System.out.println("2 - Disregard Message");
                        System.out.println("3 - Store Message to send later");
                        System.out.print("Select an option: ");
                        String actionChoice = scanner.nextLine();
                        
                        String statusMessage = messageManager.SentMessage(actionChoice, msgId, hash, recipient, text);
                        System.out.println(statusMessage);
                    break;
                    
                    case 2:
                        // Option 2) Show recently sent messages - Coming Soon.
                        System.out.println("Coming Soon.");
                    break;
                    
                    case 3:
                        running = false;
                        // Display accumulated total messages sent upon exit
                        // Fixed typo from returnTotalMessagess() to returnTotalMessages()
                        System.out.println("\nTotal number of messages sent: " + messageManager.returnTotalMessages());
                        System.out.println("Goodbye!");
                    break;
                    
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, or 3.");
                    break;
                }
            }
        
    }
}