package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    
    @Test
    public void testAdd() {
        PhoneBook phoneBook = new PhoneBook();
        int result = phoneBook.add("John", "1234567890");
        assertEquals(1, result);
    }
    
    @Test
    public void testFindByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John", "1234567890");
        String result = phoneBook.findByNumber("1234567890");
        assertEquals("John", result);
    }
    
    @Test
    public void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John", "1234567890");
        String result = phoneBook.findByName("John");
        assertEquals("1234567890", result);
    }
    
    @Test
    public void testPrintAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("John", "1234567890");
        phoneBook.add("Jane", "0987654321");
        String result = phoneBook.printAllNames();
        assertEquals("Jane\nJohn", result);
    }
}
