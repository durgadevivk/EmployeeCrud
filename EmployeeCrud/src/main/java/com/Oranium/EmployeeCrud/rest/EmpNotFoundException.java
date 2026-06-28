package com.Oranium.EmployeeCrud.rest;

public class EmpNotFoundException extends RuntimeException{

    public EmpNotFoundException(String message){
        super(message);

    }

    public EmpNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public EmpNotFoundException(Throwable cause) {
        super(cause);
    }

    public EmpNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public EmpNotFoundException() {
    }
}

