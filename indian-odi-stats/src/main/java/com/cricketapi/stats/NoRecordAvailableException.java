package com.cricketapi.stats;

public class NoRecordAvailableException extends RuntimeException{
    public NoRecordAvailableException(String message) {
    	super(message);
    }
}
