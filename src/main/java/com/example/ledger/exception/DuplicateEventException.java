package com.example.ledger.exception;

import com.example.ledger.entity.Event;

import lombok.Getter;

@Getter
public class DuplicateEventException extends RuntimeException {

	 private final Event existingEvent;

	    public DuplicateEventException(Event existingEvent) {
	        this.existingEvent = existingEvent;
	    }

}
