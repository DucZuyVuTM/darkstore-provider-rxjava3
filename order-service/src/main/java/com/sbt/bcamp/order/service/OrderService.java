package com.sbt.bcamp.order.service;

import com.sbt.bcamp.order.entity.GoodsList;
import com.sbt.bcamp.order.entity.Order;
import com.sbt.bcamp.order.entity.OrderStatus;
import com.sbt.bcamp.order.repository.GoodsListRepository;
import com.sbt.bcamp.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final GoodsListRepository goodsListRepository;

    public List<Order> findAll() {
        List<Order> orders = new java.util.ArrayList<>();
        orderRepository.findAll().forEach(orders::add);
        return orders;
    }

    public Order findById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order create(Order order) {
        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.SUBMITTED);
        }
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }

    public Order update(Order order) {
        findById(order.getId());
        return orderRepository.save(order);
    }

    public void delete(Integer id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        goodsListRepository.deleteByOrderId(id);
        orderRepository.deleteById(id);
    }

    // --- GoodsList operations ---

    public List<GoodsList> getGoodsByOrderId(Integer orderId) {
        Order order = findById(orderId);
        return goodsListRepository.findByOrderId(orderId);
    }

    public GoodsList getGoodsById(Integer orderId, Integer goodId) {
        findById(orderId);
        return goodsListRepository.findByOrderIdAndGoodId(orderId, goodId)
                .orElseThrow(() -> new RuntimeException(
                        "Goods not found for order " + orderId + " and good " + goodId));
    }

    public GoodsList createGoods(GoodsList goodsList) {
        findById(goodsList.getOrderId());

        if (goodsListRepository.existsByOrderIdAndGoodId(goodsList.getOrderId(), goodsList.getGoodId())) {
            throw new RuntimeException(
                    "Goods already exists for order " + goodsList.getOrderId() + " and good " + goodsList.getGoodId());
        }

        return goodsListRepository.save(goodsList);
    }

    public GoodsList updateGoods(GoodsList goodsList) {
        findById(goodsList.getOrderId());
        GoodsList existing = goodsListRepository.findByOrderIdAndGoodId(
                        goodsList.getOrderId(), goodsList.getGoodId())
                .orElseThrow(() -> new RuntimeException(
                        "Goods not found for order " + goodsList.getOrderId() + " and good " + goodsList.getGoodId()));
        goodsList.setId(existing.getId());
        return goodsListRepository.save(goodsList);
    }

    public void deleteGoods(Integer orderId, Integer goodId) {
        findById(orderId);
        GoodsList goodsList = goodsListRepository.findByOrderIdAndGoodId(orderId, goodId)
                .orElseThrow(() -> new RuntimeException(
                        "Goods not found for order " + orderId + " and good " + goodId));
        goodsListRepository.delete(goodsList);
    }
}
