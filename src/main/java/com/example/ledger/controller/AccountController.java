package com.example.ledger.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.service.EventService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/accounts")

public class AccountController {

    @Autowired
    private  EventService service;

    @GetMapping("/{accountId}/balance")
    public BalanceResponse getBalance(
            @PathVariable String accountId
    ) {

        return service.getBalance(accountId);
    }
}