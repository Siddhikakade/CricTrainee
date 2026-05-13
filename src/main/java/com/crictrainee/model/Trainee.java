package com.crictrainee.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "trainees")
public class Trainee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String sport;
    private String batchName;
    private Double feePaid;
    private Double totalFee;
    private Double remainingFee;

}