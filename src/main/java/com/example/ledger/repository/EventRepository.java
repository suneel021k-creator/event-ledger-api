package com.example.ledger.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ledger.entity.Event;

public interface EventRepository extends JpaRepository<Event, String> {
	List<Event> findByAccountIdOrderByEventTimestampAsc(String accountId);

	Optional<Event> findByEventId(String eventId);

}
