package com.example.LoanDefaultRisk.repository;

import com.example.LoanDefaultRisk.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
 
}

