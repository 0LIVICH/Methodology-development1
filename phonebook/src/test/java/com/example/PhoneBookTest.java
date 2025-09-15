package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    
    @Test
    public void testPhoneBookCreation() {
        PhoneBook phoneBook = new PhoneBook();
        assertNotNull(phoneBook);
    }
}
