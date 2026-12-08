package com.sbt.bcamp.supplier.dto;

public record GoodRequest(
        String name,
        int stockQuantity,
        double price,
        Long supplierId
) {}
