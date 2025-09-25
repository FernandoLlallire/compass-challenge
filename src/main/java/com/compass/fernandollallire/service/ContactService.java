package com.compass.fernandollallire.service;

import com.compass.fernandollallire.dto.Accuracy;
import com.compass.fernandollallire.model.Contact;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    public List<Contact> loadContactsFromCsv() {
        List<Contact> contacts = new ArrayList<>();

        try {
            ClassPathResource resource = new ClassPathResource("static/SampleCode.csv");

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

                String line;
                boolean isFirstLine = true;

                while ((line = reader.readLine()) != null) {
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue;
                    }

                    Contact contact = parseCsvLine(line);
                    if (contact != null) {
                        contacts.add(contact);
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
        }

        return contacts;
    }

    public List<Contact> loadContactsFromFile(MultipartFile file) {
        List<Contact> contacts = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                Contact contact = parseCsvLine(line);
                if (contact != null) {
                    contacts.add(contact);
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading uploaded file: " + e.getMessage());
        }

        return contacts;
    }

    private Contact parseCsvLine(String line) {
        try {
            String[] parts = parseCsvValues(line);

            if (parts.length >= 6) {
                String contactID = parts[0].trim().toLowerCase();
                String name = parts[1].trim().toLowerCase();
                String lastName = parts[2].trim().toLowerCase();
                String email = parts[3].trim().toLowerCase();
                String postalZip = parts[4].trim().toLowerCase();
                String address = parts[5].trim().toLowerCase();

                return new Contact(contactID, name, lastName, email, postalZip, address);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error parsing contact ID: " + e.getMessage());
        }

        return null;
    }

    private String[] parseCsvValues(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder currentValue = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(currentValue.toString().trim());
                currentValue = new StringBuilder();
            } else {
                currentValue.append(c);
            }
        }

        values.add(currentValue.toString().trim());
        return values.toArray(new String[0]);
    }

    public void writeOutputToCsv(List<Accuracy> accuracyList) throws IOException {
        try (FileWriter writer = new FileWriter("output.txt", false)) {
            // Write CSV header
            writer.write("contactIdSource,contactIdMatch,Accuracy\n");

            // Write data rows
            for (Accuracy accuracy : accuracyList) {
                writer.write(String.format("%s,%s,%s\n",
                    accuracy.getContactIdSource(),
                    accuracy.getContactIdMatch(),
                    accuracy.getAccuracy()));
            }
        }
    }
}