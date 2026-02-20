package com.learning.bank;

public class AmountLesserThanBalanceException extends Exception {
    public AmountLesserThanBalanceException(String message){
        super(message);
    }
}
