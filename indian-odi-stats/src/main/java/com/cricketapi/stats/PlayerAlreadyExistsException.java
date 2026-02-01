package com.cricketapi.stats;

public class PlayerAlreadyExistsException extends RuntimeException{
	PlayerAlreadyExistsException(String message){
		super(message);
	}
}
