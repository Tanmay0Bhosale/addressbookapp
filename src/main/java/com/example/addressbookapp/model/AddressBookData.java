package com.example.addressbookapp.model;

public class AddressBookData {

    private int id;
    private String name;
    private String address;
    private String phoneNumber;

    public AddressBookData(int id, String name, String address, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}