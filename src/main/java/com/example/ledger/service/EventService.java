package com.example.ledger.service;

import java.util.List;


import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.dto.EventRequest;
import com.example.ledger.entity.Event;

public interface EventService {

	public Event createEvent(EventRequest request);

	public Event getEvent(String id);

	public List<Event> getEventsByAccount(String accountId);

	public BalanceResponse getBalance(String accountId);

}
