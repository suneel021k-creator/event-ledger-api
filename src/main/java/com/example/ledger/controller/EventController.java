package com.example.ledger.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ledger.dto.EventRequest;
import com.example.ledger.entity.Event;
import com.example.ledger.exception.DuplicateEventException;
import com.example.ledger.service.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/events")
//@RequiredArgsConstructor
public class EventController {

	@Autowired
    private EventService service;

    @PostMapping
    public ResponseEntity<?> createEvent(@Valid @RequestBody EventRequest request) {

        try {

            Event event = service.createEvent(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(event);

        } catch (DuplicateEventException ex) {

            return ResponseEntity.status(HttpStatus.OK)
                    .body(ex.getExistingEvent());
        }
    }

    @GetMapping("/{id}")
    public Event getEvent(@PathVariable String id) {

        return service.getEvent(id);
    }

    @GetMapping
    public List<Event> getByAccount(
            @RequestParam String account
    ) {

        return service.getEventsByAccount(account);
    }
}