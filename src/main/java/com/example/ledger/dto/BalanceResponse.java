package com.example.ledger.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BalanceResponse {

    public BalanceResponse(String string, double d) {
		// TODO Auto-generated constructor stub
	}
	private String accountId;
    private BigDecimal balance;
}