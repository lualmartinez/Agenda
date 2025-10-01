/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LMartinez
 */
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class AddressBook {
       private HashMap<String, String> contacts; 
    private final String fileName = "contacts.csv"; 

    public AddressBook() {
        contacts = new HashMap<>();
        load(); 
    }
    
      // Cargar contactos desde archivo
    public void load() {
        contacts.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    contacts.put(data[0], data[1]);
                }
            }
            System.out.println("Contactos cargados correctamente.");
        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo, se creara uno nuevo.");
        }
    }

    // Guardar contactos en archivo
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
            System.out.println("Contactos guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar los contactos.");
        }
    }

    // Listar contactos
    public void list() {
        System.out.println("Contactos:");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Crear contacto
    public void create(String number, String name) {
        if (contacts.containsKey(number)) {
            System.out.println("Ya existe un contacto con ese numero.");
        } else {
            contacts.put(number, name);
            save();
            System.out.println("Contacto agregado.");
        }
    }

    // Eliminar contacto
    public void delete(String number) {
        if (contacts.remove(number) != null) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("No existe un contacto con ese numero.");
        }
    }
}

