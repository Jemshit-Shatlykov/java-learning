package com.contactbook;

import java.io.*;
import java.util.*;

public class FileManager {
    public void saveToTextFile(List<Contact> contacts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"))){
            for (Contact contact : contacts) {
                bw.write(contact.toString());
                bw.newLine();
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public List<Contact> loadFromTextFile() {
        List<Contact> contacts = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("contacts.txt"))){
            String line;

            while((line = br.readLine()) != null){
                String[] parts = line.split(",\\s*");

                String name = parts[0];
                String phone = parts[1];
                String email = parts[2];

                Contact contact = new Contact(name, phone, email);
                contacts.add(contact);
            }
        } catch(IOException e){
            e.printStackTrace();
        }

        return contacts;
    }
}
