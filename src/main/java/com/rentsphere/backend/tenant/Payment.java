package com.rentsphere.backend.tenant;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tenantId;
    private String tenantName;
    private double amount;
    private String paymentDate;
    private String month;
}