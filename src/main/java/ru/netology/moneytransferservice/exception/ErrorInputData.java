package ru.netology.moneytransferservice.exception;

public class ErrorInputData extends RuntimeException{
    public ErrorInputData(String msg) {
        super(msg);
    }
}
