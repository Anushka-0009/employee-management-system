package com.ty.Employee.Management.ExceptionHandler;

import com.ty.Employee.Management.service.EmployeeServiceImplement;

import java.util.List;

public class Validation extends RuntimeException {
    private final Object error;  // can be List<String>, String, Map, etc.

    // You can pass List<String> or any object
    public Validation(List<String> strings, Object error) {
        super(error.toString());   // sets the message in the Exception
        this.error = error;
    }



    public Object getError() {
        return this.error;
    }

}
