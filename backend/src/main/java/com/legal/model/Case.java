package com.legal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cases")
@Data
public class Case {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String clientName;
    private String status;
}