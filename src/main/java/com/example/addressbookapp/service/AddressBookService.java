package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressBookService implements IAddressBookService {

    @Override
    public List<AddressBookData> getAll() {
        return null;
    }

    @Override
    public AddressBookData getById(int id) {
        return null;
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        return null;
    }

    @Override
    public AddressBookData update(int id, AddressBookDTO dto) {
        return null;
    }

    @Override
    public void delete(int id) {

    }
}