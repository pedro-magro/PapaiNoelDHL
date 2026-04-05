package org.exception;

public class CapitalException extends Exception{
    String message;

    public CapitalException(String message){
        super(message);
    }
}
