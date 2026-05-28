package com.example.ledger.entity;


import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
//@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

	public Event(String eventId2, String accountId2, EventType from, BigDecimal amount2, String currency2,
			String eventTimestamp2, Object object) {
	}

	@Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
	@Column(nullable = false, unique = true)
	private String eventId;

	@Column(nullable = false)
	private String accountId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EventType type;

	@Column(nullable = false)
	private BigDecimal amount;

	@Column(nullable = false)
	private String currency;

	@Column(nullable = false)
	private String eventTimestamp;

  @Lob
//	@Column(columnDefinition = "TEXT")
	private String metadata;
}