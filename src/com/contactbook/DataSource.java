package com.contactbook;

import java.util.ArrayList;
import java.util.List;

public class DataSource {
    public static List<Contact> dataLoader() {
        List<Contact> contacts = new ArrayList<>();
        contacts.add(new Contact("Jemshit", "+8612345", "jemshit@email.com"));
        contacts.add(new Contact("Alibek", "+8698765", "alibek@email.com"));
        contacts.add(new Contact("Maria", "+8612346", "maria@gmail.com"));
        contacts.add(new Contact("Zhang Wei", "+8612347", "zhangwei@outlook.com"));
        contacts.add(new Contact("Sarah", "+8612348", "sarah@yahoo.com"));
        contacts.add(new Contact("David", "+8612349", "david@hotmail.com"));
        contacts.add(new Contact("Aisha", "+8612350", "aisha@gmail.com"));
        contacts.add(new Contact("Ivan", "+8612351", "ivan@mail.com"));
        contacts.add(new Contact("Lina", "+8612352", "lina@gmail.com"));
        contacts.add(new Contact("Omar", "+8612353", "omar@gmail.com"));

        return contacts;
    }
}
