package com.sbt.bcamp.order.dto;

public record GoodsListRequest(
        Integer id,
        Integer orderId,
        Integer goodId,
        Integer count
) {}
