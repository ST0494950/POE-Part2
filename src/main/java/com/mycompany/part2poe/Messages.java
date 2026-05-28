/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2poe;

import java.util.Random;
/**
 *
 * @author Student
 */
public class Messages {
    private int totalMessagesSent = 0;

    // Helper validation for 10 character constraint on ID
    public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }

    // Generates a random 10-digit tracking number
    public int generateMessageID() {
        Random rand = new Random();
        // Generates an integer between 1000000000 and 1999999999 to guarantee 10 digits
        return 1000000000 + rand.nextInt(1000000000);
    }

    // Validates phone number length and structural requirements
    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.length() <= 10 && (cellNumber.startsWith("+") || cellNumber.startsWith("0"))) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    // Validates total message text boundary length limits
    public String validateMessageLength(String messageText) {
        if (messageText == null) return "Message exceeds 250 characters by 0; please reduce the size.";
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededBy = messageText.length() - 250;
            return "Message exceeds 250 characters by " + exceededBy + "; please reduce the size.";
        }
    }

    // Generates uppercase signature hashes (Format -> 00:0:HITHANKS)
    public String createMessageHash(int messageID, int messageNum, String messageText) {
        String idStr = String.valueOf(messageID).substring(0, 2);
        
        // Isolate words to extract bookends
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0].replaceAll("[^a-zA-Z]", "") : "";
        String lastWord = words.length > 0 ? words[words.length - 1].replaceAll("[^a-zA-Z]", "") : "";
        
        String combinedHash = idStr + ":" + messageNum + ":" + firstWord + lastWord;
        return combinedHash.toUpperCase();
    }

    // Process selection array states, formatting standard structural print responses
    public String SentMessage(String selection, int id, String hash, String recipient, String text) {
        if (selection.equals("1") || selection.equalsIgnoreCase("Send Message")) {
            totalMessagesSent++;
            displayFullDetails(id, hash, recipient, text);
            return "Message successfully sent.";
        } else if (selection.equals("2") || selection.equalsIgnoreCase("Disregard Message")) {
            return "Press 0 to delete the message.";
        } else if (selection.equals("3") || selection.equalsIgnoreCase("Store Message to send later")) {
            storeMessage(id, hash, recipient, text);
            return "Message successfully stored.";
        }
        return "Invalid selection.";
    }

    // 7. Full details explicitly ordered: Message ID, Message Hash, Recipient, Message
    private void displayFullDetails(int id, String hash, String recipient, String text) {
        System.out.println("\n=============================");
        System.out.println("MESSAGE DETAILS:");
        System.out.println("Message ID: " + id);
        System.out.println("Message Hash: " + hash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + text);
        System.out.println("=============================");
    }

    // Research Goal: Structured string manual injection to generate valid JSON format directly
    public void storeMessage(int id, String hash, String recipient, String text) {
        String jsonStructure = "{\n" +
                "  \"messageId\": \"" + id + "\",\n" +
                "  \"messageHash\": \"" + hash + "\",\n" +
                "  \"recipient\": \"" + recipient + "\",\n" +
                "  \"messageText\": \"" + text.replace("\"", "\\\"") + "\"\n" +
                "}";
        System.out.println("\n[JSON System Storage Export Saved]:");
        System.out.println(jsonStructure);
    }

    public int returnTotalMessages() {
        return totalMessagesSent;
    }
}