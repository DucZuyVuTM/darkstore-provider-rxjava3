package com.sbt.bcamp.order.controller;

import com.sbt.bcamp.order.dto.GoodsListRequest;
import com.sbt.bcamp.order.dto.OrderRequest;
import com.sbt.bcamp.order.entity.GoodsList;
import com.sbt.bcamp.order.entity.Order;
import com.sbt.bcamp.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Value("${server.instance.id:order-service-1}")
    private String instanceId;

    // --- Order endpoints ---

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Integer id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request) {
        Order order = new Order();
        order.setId(request.id());
        order.setDarkstoreId(request.darkstoreId());
        order.setStatus(request.status());
        order.setCreatedAt(request.createdAt());
        Order created = orderService.create(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Integer id,
                                             @RequestBody OrderRequest request) {
        Order order = new Order();
        order.setId(id);
        order.setDarkstoreId(request.darkstoreId());
        order.setStatus(request.status());
        order.setCreatedAt(request.createdAt());
        return ResponseEntity.ok(orderService.update(order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer id) {
        orderService.delete(id);
        return ResponseEntity.ok().build();
    }

    // --- GoodsList endpoints ---

    @GetMapping("/{orderId}/goods")
    public ResponseEntity<List<GoodsList>> getGoodsByOrder(@PathVariable Integer orderId) {
        return ResponseEntity.ok(orderService.getGoodsByOrderId(orderId));
    }

    @GetMapping("/{orderId}/goods/{goodId}")
    public ResponseEntity<GoodsList> getGoodsByOrderAndGood(@PathVariable Integer orderId,
                                                            @PathVariable Integer goodId) {
        return ResponseEntity.ok(orderService.getGoodsById(orderId, goodId));
    }

    @PostMapping("/{orderId}/goods")
    public ResponseEntity<GoodsList> addGoodsToOrder(@PathVariable Integer orderId,
                                                     @RequestBody GoodsListRequest request) {
        GoodsList goodsList = new GoodsList();
        goodsList.setOrderId(orderId);
        goodsList.setGoodId(request.goodId());
        goodsList.setCount(request.count());
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createGoods(goodsList));
    }

    @PutMapping("/{orderId}/goods/{goodId}")
    public ResponseEntity<GoodsList> updateGoodsInOrder(@PathVariable Integer orderId,
                                                        @PathVariable Integer goodId,
                                                        @RequestBody GoodsListRequest request) {
        GoodsList goodsList = new GoodsList();
        goodsList.setOrderId(orderId);
        goodsList.setGoodId(goodId);
        goodsList.setCount(request.count());
        return ResponseEntity.ok(orderService.updateGoods(goodsList));
    }

    @DeleteMapping("/{orderId}/goods/{goodId}")
    public ResponseEntity<Void> removeGoodsFromOrder(@PathVariable Integer orderId,
                                                     @PathVariable Integer goodId) {
        orderService.deleteGoods(orderId, goodId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/health/instance")
    public ResponseEntity<Map<String, String>> getInstanceInfo() {
        return ResponseEntity.ok(Map.of("instanceId", instanceId));
    }
}
