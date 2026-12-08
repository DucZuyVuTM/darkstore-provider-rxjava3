package com.sbt.bcamp.supplier.service;

import com.sbt.bcamp.supplier.dto.GoodRequest;
import com.sbt.bcamp.supplier.dto.SupplierRequest;
import com.sbt.bcamp.supplier.entity.Good;
import com.sbt.bcamp.supplier.entity.Supplier;
import com.sbt.bcamp.supplier.repository.GoodRepository;
import com.sbt.bcamp.supplier.repository.SupplierRepository;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Slf4j
@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final GoodRepository goodRepository;

    public SupplierService(SupplierRepository supplierRepository, GoodRepository goodRepository) {
        this.supplierRepository = supplierRepository;
        this.goodRepository = goodRepository;
    }

    public Flux<Supplier> getAllSuppliers() {
        return Mono.fromCallable(supplierRepository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .filter(s -> s.getName() != null);
    }

    public Mono<Supplier> getSupplierById(Long id) {
        return Mono.fromCallable(() -> supplierRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(new RuntimeException("Supplier not found")));
    }

    public Mono<Supplier> createSupplier(SupplierRequest request) {
        Supplier supplier = new Supplier();
        supplier.setName(request.name());
        supplier.setAddress(request.address());

        return Mono.fromCallable(() -> supplierRepository.save(supplier))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Supplier> updateSupplier(Long id, SupplierRequest request) {
        return Mono.fromCallable(() -> supplierRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Supplier not found")))
                .flatMap(supplier -> {
                    supplier.setName(request.name());
                    supplier.setAddress(request.address());
                    return Mono.fromCallable(() -> supplierRepository.save(supplier))
                            .subscribeOn(Schedulers.boundedElastic());
                });
    }

    public Mono<Void> deleteSupplier(Long id) {
        return Mono.fromRunnable(() -> supplierRepository.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    // === Goods ===

    public Flux<Good> getAllGoods() {
        return Mono.fromCallable(goodRepository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .filter(g -> g.getName() != null);
    }

    public Mono<Good> getGoodById(Long id) {
        return Mono.fromCallable(() -> goodRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(new RuntimeException("Good not found")));
    }

    public Flux<Good> getGoodsBySupplierId(Long supplierId) {
        return Mono.fromCallable(() -> goodRepository.findBySupplierId(supplierId))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }

    public Mono<Good> createGood(GoodRequest request) {
        return Mono.fromCallable(() -> supplierRepository.findById(request.supplierId()))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(new RuntimeException("Supplier not found")))
                .flatMap(supplier -> {
                    Good good = new Good();
                    good.setName(request.name());
                    good.setStockQuantity(request.stockQuantity());
                    good.setPrice(request.price());
                    good.setSupplier(supplier);

                    return Mono.fromCallable(() -> goodRepository.save(good))
                            .subscribeOn(Schedulers.boundedElastic());
                });
    }

    public Mono<Good> updateGood(Long id, GoodRequest request) {
        return Mono.fromCallable(() -> goodRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Good not found")))
                .flatMap(good -> {
                    good.setName(request.name());
                    good.setStockQuantity(request.stockQuantity());
                    good.setPrice(request.price());
                    return Mono.fromCallable(() -> goodRepository.save(good))
                            .subscribeOn(Schedulers.boundedElastic());
                });
    }

    public Mono<Void> deleteGood(Long id) {
        return Mono.fromRunnable(() -> goodRepository.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    // === Stock Check ===

    public boolean checkStock(Long goodId, int quantity) {
        return goodRepository.findById(goodId).map(good -> {
            boolean available = good.getStockQuantity() >= quantity;
            log.info("Check stock for goodId={}, requested={}, available={}", goodId, quantity, available);
            return available;
        }).orElse(false);
    }
}
