package com.orderflow.order.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.orderflow.order.domain.Order;
import com.orderflow.order.domain.OrderStatus;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class OrderRepositoryTest {

    @Autowired
    OrderRepository orderRepository;

    @PersistenceContext
    EntityManager em;

    private Order newOrder() {
        Order order = new Order("test-customer");
        order.addItem("p-1", 2, new BigDecimal("10.50"));
        order.addItem("p-2", 1, new BigDecimal("5.00"));
        return order;
    }

    @Test
    void savesOrderWithItemsAndReloadsFromDatabase() {
        Order saved = orderRepository.saveAndFlush(newOrder());
        em.clear();

        Order loaded = orderRepository.findWithItemsById(saved.getId()).orElseThrow();

        assertThat(loaded.getStatus()).isEqualTo(OrderStatus.PENDING);
        assertThat(loaded.getVersion()).isEqualTo(0L);
        assertThat(loaded.getItems()).hasSize(2);
        assertThat(loaded.getTotalAmount()).isEqualByComparingTo("26.00");
        assertThat(loaded.getCreatedAt()).isNotNull();
    }

    @Test
    void findsOrdersByStatus() {
        Order saved = orderRepository.saveAndFlush(newOrder());
        em.clear();

        assertThat(orderRepository.findByStatus(OrderStatus.PENDING))
                .extracting(Order::getId).contains(saved.getId());
        assertThat(orderRepository.findByStatus(OrderStatus.CANCELLED))
                .extracting(Order::getId).doesNotContain(saved.getId());
    }
}