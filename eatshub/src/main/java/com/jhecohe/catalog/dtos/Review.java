package com.jhecohe.catalog.dtos;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {
	
	private String customerId;
	private String customerNamer;
	private Integer raiting;
	private String comment;
	private Instant timestamp;
}
