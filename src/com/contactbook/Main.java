package com.contactbook;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Contact> contacts = DataSource.dataLoader();

        // Text file approach
        FileManager fm = new FileManager();
        fm.saveToTextFile(contacts);

        List<Contact> loadedFromText = fm.loadFromTextFile();
        System.out.println("=== Loaded from Text File ===");
        loadedFromText.forEach(System.out::println);

        // Serialization approach
        SerializationManager sm = new SerializationManager();
        sm.saveToSerFile(contacts);
        List<Contact> loadedFromSer = sm.loadFromSerFile();
        System.out.println("\n=== Loaded from Ser File ===");
        loadedFromSer.forEach(System.out::println);

        // java.nio.file checks
        CheckFiles cf = new CheckFiles();
        cf.checkAndCleanFiles();
    }
}
