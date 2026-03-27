package com.example.addressbookapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    // GET
    @GetMapping("/")
    public ResponseEntity<String> getAll() {
        return ResponseEntity.ok("GET Call Successful");
    }

    // GET BY ID
    @GetMapping("/get/{id}")
    public ResponseEntity<String> getById(@PathVariable int id) {
        return ResponseEntity.ok("GET by ID: " + id);
    }

    // POST
    @PostMapping("/create")
    public ResponseEntity<String> create() {
        return ResponseEntity.ok("POST Call Successful");
    }

    // PUT
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable int id) {
        return ResponseEntity.ok("PUT Call Successful for id: " + id);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        return ResponseEntity.ok("DELETE Call Successful for id: " + id);
    }
}