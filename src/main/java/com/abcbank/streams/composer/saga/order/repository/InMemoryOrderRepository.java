package com.abcbank.streams.composer.saga.order.repository;

import com.abcbank.streams.composer.saga.order.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of OrderRepository.
 * Stores orders in a ConcurrentHashMap keyed by order ID.
 */
@Repository
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> store = new ConcurrentHashMap<>();

    /**
     * Save or update an order in memory.
     * @param order the order to save
     * @return the saved order
     */
    @Override
    public Order save(Order order) {
        System.out.println("in InMemoryOrderRepository saving Order: "+order);
        store.put(order.getId(), order);
        return order;
    }

    /**
     * Find an order by its ID.
     * @param id the order ID
     * @return an Optional containing the order if found
     */
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    /**
     * Return all orders in memory.
     * @return a collection of all stored orders
     */
    public Collection<Order> findAll() {
        return store.values();
    }

    /**
     * Clear the repository (useful for tests).
     */
    public void clear() {
        store.clear();
    }
}
