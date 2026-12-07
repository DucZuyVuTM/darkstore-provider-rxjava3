package com.sbt.bcamp.delivery.repository;

import com.sbt.bcamp.delivery.entity.Delivery;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryRepository extends CrudRepository<Delivery, Integer> {

    List<Delivery> findByOrderId(Integer orderId);
}
