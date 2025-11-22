package com.himanshu.EnterpriseOperationsManager.entity;

import com.himanshu.EnterpriseOperationsManager.entity.type.RoleType;
import jakarta.persistence.*;
import lombok.*;



@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Entity
//@Table(name = "staff")
//@PrimaryKeyJoinColumn(name = "id")
public class Staff extends User {

    @Enumerated(EnumType.STRING)
    private RoleType role;

}
