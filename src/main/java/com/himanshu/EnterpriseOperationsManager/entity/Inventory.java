package com.himanshu.EnterpriseOperationsManager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.himanshu.EnterpriseOperationsManager.entity.baseEntity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.validator.constraints.Length;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "inventories",
        uniqueConstraints = {
                @UniqueConstraint(name = "product_name", columnNames = "name")
        })
public class Inventory extends BaseEntity {

    @NotNull(message = "Name can Name cannot be null")
    @Size(min = 2, max = 30, message = "Name can be in b/t 2-30 characters")
    private String name;

    @Column(nullable = false)
    @Length(max = 300)
    private String description;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    @Positive(message = "Price can not be Negative or Null")
    private Double price;

    @Column(nullable = false)
    @Positive(message = "Minimum 1 Quantity Required")
    private Integer stockQuantity;

    @JsonIgnore
    @OneToMany(mappedBy = "inventory", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems = new ArrayList<>();
}
