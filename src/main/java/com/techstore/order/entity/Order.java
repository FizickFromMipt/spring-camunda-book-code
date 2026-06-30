package com.techstore.order.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// JPA-сущность заказа, маппится на таблицу orders (раздел 11.3)
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false, unique = true)
    private String orderId;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "order_total", nullable = false)
    private Integer orderTotal;

    @Column(name = "final_price")
    private Integer finalPrice;

    @Column(name = "discount")
    private Integer discount = 0;

    @Column(name = "status", nullable = false)
    private String status = "NEW";

    @Column(name = "process_instance_id")
    private String processInstanceId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    @OneToMany(mappedBy = "orderId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public Order() {
    }

    public Order(String orderId, String customerName, Integer orderTotal) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderTotal = orderTotal;
    }

    // Глава 11.3: геттеры и сеттеры для всех полей; setStatus обновляет updatedAt
}
