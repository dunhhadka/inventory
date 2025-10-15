package org.example.loyalty.loyalty.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String address;

    private int targetId;

    @Enumerated(value = EnumType.STRING)
    private TargetType type;

    public enum TargetType {
        CUSTOMER
    }
}
