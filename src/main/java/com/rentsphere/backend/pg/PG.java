package com.rentsphere.backend.pg;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PG {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private double price;
    private String description;

    private Long ownerId; // 🔥 NEW
}