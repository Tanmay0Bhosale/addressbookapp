package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.exception.AddressBookException;
import com.example.addressbookapp.model.AddressBookData;
import com.example.addressbookapp.repository.AddressBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressBookService implements IAddressBookService {

    @Autowired
    private AddressBookRepository repository;

    @Override
    public List<AddressBookData> getAll() {
        return repository.findAll();
    }

    @Override
    public AddressBookData getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new AddressBookException("Contact not found"));
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        AddressBookData data = new AddressBookData(
                dto.getName(),
                dto.getAddress(),
                dto.getPhoneNumber()
        );
        return repository.save(data);
    }

    @Override
    public AddressBookData update(int id, AddressBookDTO dto) {
        AddressBookData data = getById(id);
        if (data != null) {
            data.setName(dto.getName());
            data.setAddress(dto.getAddress());
            data.setPhoneNumber(dto.getPhoneNumber());
            return repository.save(data);
        }
        return null;
    }

    @Override
    public void delete(int id) {
        repository.deleteById(id);
    }
}