package com.sbt.bcamp.order.repository;

import com.sbt.bcamp.order.entity.Order;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends CrudRepository<Order, Integer> {

    Optional<Order> findById(Integer id);

    List<Order> findAll();
}
