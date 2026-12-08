package com.sbt.bcamp.order.service;

import com.sbt.bcamp.order.client.SupplierClient;
import com.sbt.bcamp.order.client.SupplierClient.StockCheckResponse;
import com.sbt.bcamp.order.dto.OrderRequest;
import com.sbt.bcamp.order.entity.GoodsList;
import com.sbt.bcamp.order.entity.Order;
import com.sbt.bcamp.order.repository.GoodsListRepository;
import com.sbt.bcamp.order.repository.OrderRepository;
import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final GoodsListRepository goodsListRepository;
    private final SupplierClient supplierClient;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Tracer tracer; 

    public List<Order> findAll() {
        List<Order> orders = new java.util.ArrayList<>();
        orderRepository.findAll().forEach(orders::add);
        return orders;
    }

    public Order findById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order create(OrderRequest request) {
        if (request.goodId() != null && request.quantity() != null) {
            StockCheckResponse stockResponse;
            try {
                stockResponse = supplierClient.checkStock(request.goodId(), request.quantity());
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                        "Cannot connect to Supplier Service", e);
            }

            if (stockResponse == null || !stockResponse.isAvailable()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Insufficient stock for the item!");
            }
        }

        Order order = new Order();
        order.setDarkstoreId(request.darkstoreId());
        order.setStatus(request.status());
        order.setCreatedAt(request.createdAt());

        Order saved = orderRepository.save(order);

        kafkaTemplate.send("order-created-topic",
                String.valueOf(saved.getId()),
                "OrderCreated:" + saved.getId());

        System.out.println("My traceId is: " + tracer.currentSpan().context().traceId());

        return saved;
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
