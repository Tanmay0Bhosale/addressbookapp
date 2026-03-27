package com.example.addressbookapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AddressBookException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handle(AddressBookException ex) {
        return ex.getMessage();
    }
}