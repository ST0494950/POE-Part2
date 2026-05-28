package com.mycompany.part2poe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessagesTest {

    private Messages messages;

    @BeforeEach
    public void setUp() {
        messages = new Messages();
    }

    @Test
    public void testCheckMessageID_Valid() {
        assertTrue(messages.checkMessageID("1234567890"), "Should return true for a 10-character ID");
        assertTrue(messages.checkMessageID("abc"), "Should return true for shorter valid IDs");
    }

    @Test
    public void testCheckMessageID_Invalid() {
        assertFalse(messages.checkMessageID("12345678901"), "Should return false for an 11-character ID");
        assertFalse(messages.checkMessageID(null), "Should return false for null IDs");
    }

    @Test
    public void testGenerateMessageID_RangeAndLength() {
        for (int i = 0; i < 100; i++) {
            int generatedId = messages.generateMessageID();
            
            // Check that it's strictly within the guaranteed bounds
            assertTrue(generatedId >= 1000000000 && generatedId <= 1999999999, 
                    "Generated ID should be within 10-digit bounds");
            
            // Validate length via string conversion
            assertEquals(10, String.valueOf(generatedId).length(), 
                    "Generated ID must be exactly 10 characters long");
        }
    }

    @Test
    public void testCheckRecipientCell_Success() {
        String expectedSuccessMsg = "Cell phone number successfully captured.";
        
        assertEquals(expectedSuccessMsg, messages.checkRecipientCell("0821234567"));
        assertEquals(expectedSuccessMsg, messages.checkRecipientCell("+278212345"));
    }

    @Test
    public void testCheckRecipientCell_Failure() {
        String expectedFailureMsg = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        
        // Too long
        assertEquals(expectedFailureMsg, messages.checkRecipientCell("082123456789"));
        // Wrong prefixes
        assertEquals(expectedFailureMsg, messages.checkRecipientCell("1234567890"));
        // Null check
        assertEquals(expectedFailureMsg, messages.checkRecipientCell(null));
    }

    @Test
    public void testValidateMessageLength_Ready() {
        String shortMessage = "Hello World!";
        // String of exactly 250 characters
        String exactMessage = "a".repeat(250); 
        
        assertEquals("Message ready to send.", messages.validateMessageLength(shortMessage));
        assertEquals("Message ready to send.", messages.validateMessageLength(exactMessage));
    }

    @Test
    public void testValidateMessageLength_Exceeded() {
        // String of 255 characters (exceeds by 5)
        String longMessage = "a".repeat(255); 
        
        assertEquals("Message exceeds 250 characters by 5; please reduce the size.", 
                messages.validateMessageLength(longMessage));
        
        // Null edge case behavior verification based on current logic
        assertEquals("Message exceeds 250 characters by 0; please reduce the size.", 
                messages.validateMessageLength(null));
    }

    @Test
    public void testCreateMessageHash() {
        int id = 1234567890;
        int msgNum = 5;
        String text = "Hi thanks for everything";
        
        // Expected behavior calculations: 
        // ID substring(0,2) = "12"
        // Words extracted/cleaned = First: "Hi" -> "HI", Last: "everything" -> "EVERYTHING"
        // Format -> "12:5:HIEVERYTHING"
        String expectedHash = "12:5:HIEVERYTHING";
        
        assertEquals(expectedHash, messages.createMessageHash(id, msgNum, text));
    }

    @Test
    public void testSentMessage_Option1_SendMessage() {
        assertEquals("Message successfully sent.", 
                messages.SentMessage("1", 12345, "HASH123", "0821112222", "Test text"));
        assertEquals(1, messages.returnTotalMessages(), "Total messages sent counter should increment by 1");

        assertEquals("Message successfully sent.", 
                messages.SentMessage("Send Message", 12345, "HASH123", "0821112222", "Test text"));
        assertEquals(2, messages.returnTotalMessages(), "Total messages sent counter should increment to 2");
    }

    @Test
    public void testSentMessage_Option2_DisregardMessage() {
        assertEquals("Press 0 to delete the message.", 
                messages.SentMessage("2", 12345, "HASH123", "0821112222", "Test text"));
        assertEquals("Press 0 to delete the message.", 
                messages.SentMessage("Disregard Message", 12345, "HASH123", "0821112222", "Test text"));
        
        assertEquals(0, messages.returnTotalMessages(), "Counter should not increment for option 2");
    }

    @Test
    public void testSentMessage_Option3_StoreMessage() {
        assertEquals("Message successfully stored.", 
                messages.SentMessage("3", 12345, "HASH123", "0821112222", "Test text"));
        assertEquals("Message successfully stored.", 
                messages.SentMessage("Store Message to send later", 12345, "HASH123", "0821112222", "Test text"));
        
        assertEquals(0, messages.returnTotalMessages(), "Counter should not increment for option 3");
    }

    @Test
    public void testSentMessage_InvalidSelection() {
        assertEquals("Invalid selection.", 
                messages.SentMessage("99", 12345, "HASH123", "0821112222", "Test text"));
        assertEquals(0, messages.returnTotalMessages(), "Counter should remain 0 on invalid selections");
    }
}