package com.sbt.bcamp.supplier.controller;

import com.sbt.bcamp.supplier.dto.GoodRequest;
import com.sbt.bcamp.supplier.dto.StockCheckResponse;
import com.sbt.bcamp.supplier.dto.SupplierRequest;
import com.sbt.bcamp.supplier.entity.Good;
import com.sbt.bcamp.supplier.entity.Supplier;
import com.sbt.bcamp.supplier.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService service;

    public SupplierController(SupplierService service) {
        this.service = service;
    }

    // === Supplier Endpoints ===

    @GetMapping
    public Flux<Supplier> getAll() {
        return service.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public Mono<Supplier> getById(@PathVariable Long id) {
        return service.getSupplierById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Supplier> create(@RequestBody SupplierRequest request) {
        return service.createSupplier(request);
    }

    @PutMapping("/{id}")
    public Mono<Supplier> update(@PathVariable Long id, @RequestBody SupplierRequest request) {
        return service.updateSupplier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteSupplier(id);
    }

    // === Good Endpoints ===

    @GetMapping("/goods")
    public Flux<Good> getAllGoods() {
        return service.getAllGoods();
    }

    @PostMapping("/goods")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Good> createGood(@RequestBody GoodRequest request) {
        return service.createGood(request);
    }

    @GetMapping("/goods/{id}")
    public Mono<Good> getGoodById(@PathVariable Long id) {
        return service.getGoodById(id);
    }

    @PutMapping("/goods/{id}")
    public Mono<Good> updateGood(@PathVariable Long id, @RequestBody GoodRequest request) {
        return service.updateGood(id, request);
    }

    @DeleteMapping("/goods/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteGood(@PathVariable Long id) {
        return service.deleteGood(id);
    }

    // === Stock Check Endpoint ===

    @GetMapping("/goods/{id}/check-stock")
    public ResponseEntity<StockCheckResponse> checkStock(@PathVariable Long id,
                                                         @RequestParam int quantity) {
        boolean available = service.checkStock(id, quantity);
        return ResponseEntity.ok(new StockCheckResponse(available));
    }
}
