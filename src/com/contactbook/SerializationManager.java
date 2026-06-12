package com.contactbook;

import java.io.*;
import java.util.*;

public class SerializationManager {
    public void saveToSerFile(List<Contact> contacts){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("contacts.ser"))) {
            oos.writeObject(contacts);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public List<Contact> loadFromSerFile(){
        List<Contact> contacts = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("contacts.ser"))){
            contacts = (List<Contact>) ois.readObject();
        } catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return contacts;
    }
}
