package com.example.addressbookapp.controller;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import com.example.addressbookapp.service.IAddressBookService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    private IAddressBookService service;

    // GET ALL
    @GetMapping("/")
    public List<AddressBookData> getAll() {
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/get/{id}")
    public AddressBookData getById(@PathVariable int id) {
        return service.getById(id);
    }

    // CREATE (UC10 FIX HERE ✅)
    @PostMapping("/create")
    public AddressBookData create(@Valid @RequestBody AddressBookDTO dto) {
        return service.create(dto);
    }

    // UPDATE (IMPORTANT FIX ✅)
    @PutMapping("/update/{id}")
    public AddressBookData update(@PathVariable int id,
                                  @Valid @RequestBody AddressBookDTO dto) {
        return service.update(id, dto);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}