package com.example.LoanDefaultRisk.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;//lombok: pas plus besoin des getters et setters.

@Data
@Entity
public class ElliBchYetsallef {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double loanAmount;
    private Double income;
    private Integer age;
    private Integer creditScore;
    private Boolean approved;
}
    

