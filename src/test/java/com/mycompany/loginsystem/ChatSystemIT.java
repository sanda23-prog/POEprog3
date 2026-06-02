/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.loginsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class ChatSystemIT {
    
    public ChatSystemIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of sendMessage method, of class ChatSystem.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        String sender = "";
        String senderCell = "";
        String recipientUsername = "";
        String recipientCell = "";
        String content = "";
        String expResult = "";
        String result = ChatSystem.sendMessage(sender, senderCell, recipientUsername, recipientCell, content);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of discardLastMessage method, of class ChatSystem.
     */
    @Test
    public void testDiscardLastMessage() {
        System.out.println("discardLastMessage");
        String expResult = "";
        String result = ChatSystem.discardLastMessage();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of getRecentlySentMessages method, of class ChatSystem.
     */
    @Test
    public void testGetRecentlySentMessages() {
        System.out.println("getRecentlySentMessages");
        String expResult = "";
        String result = ChatSystem.getRecentlySentMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displaySendersAndRecipients method, of class ChatSystem.
     */
    @Test
    public void testDisplaySendersAndRecipients() {
        System.out.println("displaySendersAndRecipients");
        String expResult = "";
        String result = ChatSystem.displaySendersAndRecipients();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestMessage method, of class ChatSystem.
     */
    @Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        String expResult = "";
        String result = ChatSystem.displayLongestMessage();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of searchByMessageID method, of class ChatSystem.
     */
    @Test
    public void testSearchByMessageID() {
        System.out.println("searchByMessageID");
        String searchID = "";
        String expResult = "";
        String result = ChatSystem.searchByMessageID(searchID);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of searchByRecipient method, of class ChatSystem.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        String recipientUsername = "";
        String expResult = "";
        String result = ChatSystem.searchByRecipient(recipientUsername);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of deleteByMessageHash method, of class ChatSystem.
     */
    @Test
    public void testDeleteByMessageHash() {
        System.out.println("deleteByMessageHash");
        String hash = "";
        String expResult = "";
        String result = ChatSystem.deleteByMessageHash(hash);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of displayFullReport method, of class ChatSystem.
     */
    @Test
    public void testDisplayFullReport() {
        System.out.println("displayFullReport");
        String expResult = "";
        String result = ChatSystem.displayFullReport();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of saveAllMessages method, of class ChatSystem.
     */
    @Test
    public void testSaveAllMessages() {
        System.out.println("saveAllMessages");
        String expResult = "";
        String result = ChatSystem.saveAllMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of returnPhoneMessages method, of class ChatSystem.
     */
    @Test
    public void testReturnPhoneMessages() {
        System.out.println("returnPhoneMessages");
        String cell = "+278575975889";
        int expResult = 0;
        int result = ChatSystem.returnPhoneMessages(cell);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessages method, of class ChatSystem.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        int expResult = 0;
        int result = ChatSystem.returnTotalMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
