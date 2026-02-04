package com.jhecohe.catalog.collections;

import java.util.List;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.jhecohe.catalog.dtos.Review;
import com.jhecohe.catalog.enums.PriceEnum;
import com.jhecohe.catalog.records.Address;
import com.jhecohe.catalog.records.ContactInfo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "restaurants")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantCollection {

	@Id
	private UUID id;
	@Indexed
	private String name;
	private Integer caapcity;
	private Address address;
	@Indexed
	private String cuisineType;
	@Indexed
	private PriceEnum priceRange;
	private String openHours;
	private String logoURL;
	private ContactInfo contactInfo;
	private List<Review> review;
}
