package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class PhoneBook {
    
    private Map<String, String> contacts = new HashMap<>();
    
    public int add(String name, String phoneNumber) {
        contacts.put(name, phoneNumber);
        return contacts.size();
    }
    
    public String findByNumber(String phoneNumber) {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            if (entry.getValue().equals(phoneNumber)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public String findByName(String name) {
        return contacts.get(name);
    }
    
    public String printAllNames() {
        TreeSet<String> sortedNames = new TreeSet<>(contacts.keySet());
        return String.join("\n", sortedNames);
    }
}
