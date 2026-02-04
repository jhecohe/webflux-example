package com.jhecohe.catalog.repository;

import java.util.UUID;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jhecohe.catalog.collections.RestaurantCollection;

@Repository
public interface RestaurantRepository extends ReactiveMongoRepository<RestaurantCollection, UUID> {

}
