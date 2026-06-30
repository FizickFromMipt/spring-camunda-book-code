package com.techstore.order.repository;

import com.techstore.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// Spring Data JPA репозиторий заказов (раздел 11.3)
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Поиск заказа по бизнес-идентификатору orderId
    Optional<Order> findByOrderId(String orderId);
}
