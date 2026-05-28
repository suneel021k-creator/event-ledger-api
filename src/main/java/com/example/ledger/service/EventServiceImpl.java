package com.example.ledger.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.dto.EventRequest;
import com.example.ledger.entity.Event;
import com.example.ledger.entity.EventType;
import com.example.ledger.exception.DuplicateEventException;
import com.example.ledger.exception.ResourceNotFoundException;
import com.example.ledger.repository.EventRepository;

import tools.jackson.databind.ObjectMapper;

@Service
//@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

	@Autowired
	private EventRepository repository;
	@Autowired
	private ObjectMapper objectMapper;

	@Override
	@Transactional
	public Event createEvent(EventRequest request) {

		// Idempotency
		repository.findByEventId(request.getEventId()).ifPresent(event -> {
			throw new DuplicateEventException(event);
		});

		EventType eventType;

		try {
			eventType = EventType.valueOf(request.getType());
		} catch (Exception e) {
			throw new IllegalArgumentException("Unknown event type. Allowed values: CREDIT, DEBIT");
		}

		String metadataJson = null;

		try {
			if (request.getMetadata() != null) {
				metadataJson = objectMapper.writeValueAsString(request.getMetadata());
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		Event event = Event.builder().eventId(request.getEventId()).accountId(request.getAccountId()).type(eventType)
				.amount(request.getAmount()).currency(request.getCurrency()).eventTimestamp(request.getEventTimestamp())
				.metadata(metadataJson).build();

		return repository.save(event);
	}

	@Override
	public Event getEvent(String id) {

		return repository.findByEventId(id).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
	}

	@Override
	public List<Event> getEventsByAccount(String accountId) {

		return repository.findByAccountIdOrderByEventTimestampAsc(accountId);
	}

	@Override
	public BalanceResponse getBalance(String accountId) {

		List<Event> events = repository.findByAccountIdOrderByEventTimestampAsc(accountId);

		BigDecimal balance = BigDecimal.ZERO;

		for (Event event : events) {

			if (event.getType() == EventType.CREDIT) {
				balance = balance.add(event.getAmount());
			} else {
				balance = balance.subtract(event.getAmount());
			}
		}

		return new BalanceResponse(accountId, balance);
	}

}