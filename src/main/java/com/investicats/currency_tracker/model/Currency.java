package com.investicats.currency_tracker.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private Double rate;
}