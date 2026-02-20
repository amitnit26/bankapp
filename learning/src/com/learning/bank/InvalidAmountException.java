package com.learning.bank;



public class InvalidAmountException extends Exception {

    // Constructor with custom message
    public InvalidAmountException(String message) {
        super(message);
    }
}
