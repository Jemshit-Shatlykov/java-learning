package com.contactbook;

import java.io.IOException;
import java.nio.file.*;

public class CheckFiles {
    public void checkAndCleanFiles(){
        Path txtPath = Paths.get("contacts.txt");
        Path serPath = Paths.get("contacts.ser");

        if(Files.exists(txtPath)){
            System.out.println("File is ready to be read");
        } else {
            System.out.println("File not found");
        }


        try {
            boolean delete = Files.deleteIfExists(serPath);

            if(delete){
                System.out.println("Cleanup: contacts.ser deleted.");
            } else {
                System.out.println("Cleanup: No contacts.ser file existed. System is already clean!");
            }
        } catch (IOException e){
            System.out.println("Failed to delete due to I/O error: " + e.getMessage());
        }
    }
}
