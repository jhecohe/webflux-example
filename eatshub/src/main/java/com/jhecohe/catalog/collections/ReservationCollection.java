package com.jhecohe.catalog.collections;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;

import com.jhecohe.catalog.enums.ReservationStatusEnum;

public class ReservationCollection {

	@Id
	private UUID id;
	private String restaurantId;
	private String customerId;
	private String customerName;
	private String customerEmail;
	private String date;
	private String time;
	private Integer partySize;
	@Indexed
	private ReservationStatusEnum status;
	private String notes;
}
