package com.compass.fernandollallire.controller;

import com.compass.fernandollallire.dto.Accuracy;
import com.compass.fernandollallire.model.Contact;
import com.compass.fernandollallire.service.ContactService;
import com.compass.fernandollallire.services.ComparationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private ContactService contactService;
    @Autowired
    private ComparationService comparationService;

    @PostMapping("/accuracy")
    public ResponseEntity<Resource> processFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            List<Contact> contacts = contactService.loadContactsFromFile(file);
            List<Accuracy> output = comparationService.compareContactList(contacts);
            contactService.writeOutputToCsv(output);

            Resource outputFile = new FileSystemResource("output.txt");

            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=output.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(outputFile);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}