package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService implements IAddressBookService {

    private List<AddressBookData> list = new ArrayList<>();
    private int idCounter = 1;

    @Override
    public List<AddressBookData> getAll() {
        return list;
    }

    @Override
    public AddressBookData getById(int id) {
        return list.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        AddressBookData data = new AddressBookData(
                idCounter++,
                dto.getName(),
                dto.getAddress(),
                dto.getPhoneNumber()
        );
        list.add(data);
        return data;
    }

    @Override
    public AddressBookData update(int id, AddressBookDTO dto) {
        AddressBookData data = getById(id);
        if (data != null) {
            list.remove(data);
            AddressBookData updated = new AddressBookData(
                    id,
                    dto.getName(),
                    dto.getAddress(),
                    dto.getPhoneNumber()
            );
            list.add(updated);
            return updated;
        }
        return null;
    }

    @Override
    public void delete(int id) {
        list.removeIf(emp -> emp.getId() == id);
    }
}