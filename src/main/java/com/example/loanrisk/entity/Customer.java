package com.example.loanrisk.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String segment;

    @Column(name = "risk_score")
    private Integer riskScore;

    public Customer() {
    }

    public Customer(String name, String segment, Integer riskScore) {
        this.name = name;
        this.segment = segment;
        this.riskScore = riskScore;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public Integer getRiskScore() {
        return riskScore;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public void setRiskScore(Integer riskScore) {
        this.riskScore = riskScore;
    }
}
