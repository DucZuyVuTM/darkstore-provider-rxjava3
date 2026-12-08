package com.sbt.bcamp.supplier.repository;

import com.sbt.bcamp.supplier.entity.Good;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoodRepository extends JpaRepository<Good, Long> {
    List<Good> findBySupplierId(Long supplierId);
}
