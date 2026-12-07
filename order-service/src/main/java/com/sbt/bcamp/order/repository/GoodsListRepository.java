package com.sbt.bcamp.order.repository;

import com.sbt.bcamp.order.entity.GoodsList;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GoodsListRepository extends CrudRepository<GoodsList, Integer> {

    Optional<GoodsList> findByOrderIdAndGoodId(Integer orderId, Integer goodId);

    List<GoodsList> findByOrderId(Integer orderId);

    void deleteByOrderId(Integer orderId);

    boolean existsByOrderIdAndGoodId(Integer orderId, Integer goodId);
}
