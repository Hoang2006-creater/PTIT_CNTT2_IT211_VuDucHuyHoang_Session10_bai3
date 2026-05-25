package com.re.session10_bai3.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class WarehouseKeeper {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String staffCode;
}
