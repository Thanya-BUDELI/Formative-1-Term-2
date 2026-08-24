package com.mycompany.assignment1prog1b;

//this is for when a bed is released or allocated
public class BedNotAvailableException extends Exception {

    public BedNotAvailableException(String message) {
        //a super is used to inherit fro  parent class
        super(message);
    }
}
