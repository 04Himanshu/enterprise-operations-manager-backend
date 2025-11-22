package com.himanshu.EnterpriseOperationsManager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.himanshu.EnterpriseOperationsManager.entity.baseEntity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "orders")
public class Order extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    private LocalDateTime orderDate;

    private String status;

//    @Positive(message = "Amount should be Positive")
//    private Double totalAmount;

    @Positive(message = "Minimum 1 Item required")
    private Integer totalItems;

    private Boolean paymentStatus;

//    @JsonIgnore
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();
}
