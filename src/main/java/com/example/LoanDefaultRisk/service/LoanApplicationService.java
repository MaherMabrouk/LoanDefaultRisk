package com.example.LoanDefaultRisk.service;

import com.example.LoanDefaultRisk.repository.LoanApplicationRepository;

import com.example.LoanDefaultRisk.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;


    public LoanApplication saveLoanApplication(LoanApplication loanApplication) {
        return loanApplicationRepository.save(loanApplication);
    }

  
    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationRepository.findAll();
    }


    public Optional<LoanApplication> getLoanApplicationById(Long uid) {
        return loanApplicationRepository.findById(uid);
    }


    public void deleteLoanApplication(Long uid) {
        loanApplicationRepository.deleteById(uid);
    }
}
