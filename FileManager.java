/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */

import java.io.*;

public class FileManager {
    public void savedata(Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("restaurant_data.txt"))) {
            oos.writeObject(data);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public void loaddata() {
        // Logic for loading data with try-catch
    }
}