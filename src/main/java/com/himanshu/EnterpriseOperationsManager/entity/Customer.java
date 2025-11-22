package com.himanshu.EnterpriseOperationsManager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.himanshu.EnterpriseOperationsManager.entity.baseEntity.BaseEntity;
import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.validator.constraints.Length;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Table(
        name = "customers",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_customer_name_email", columnNames = {"name", "username"})
        }
)
public class Customer extends BaseEntity {

    @NotNull(message = "Name cannot be null")
    @Size(min = 2, max = 30, message = "Name should be 2–30 characters")
    private String name;

    @Column(nullable = false)
    @Size(min = 8, max = 12)
    private String phone;

    @Column(nullable = false, unique = true)
    @Email(message = "Email should be valid")
    private String username;

    @Column(nullable = false)
    @Length(max = 300)
    private String address;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private RoleType role;
}


