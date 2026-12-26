package org.example;

public class InvalidBookException extends Exception{

    public InvalidBookException() {
    }

    public InvalidBookException(String message) {
        super(message);
    }
}
