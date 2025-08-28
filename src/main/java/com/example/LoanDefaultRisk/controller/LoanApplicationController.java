package com.example.LoanDefaultRisk.controller;

import com.example.LoanDefaultRisk.model.LoanApplication;
import com.example.LoanDefaultRisk.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/loan-applications")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService loanApplicationService;

    
    @PostMapping
    public ResponseEntity<LoanApplication> createLoanApplication(@RequestBody LoanApplication loanApplication) {
        LoanApplication saved = loanApplicationService.saveLoanApplication(loanApplication);
        return ResponseEntity.ok(saved);
    }

    
    @GetMapping
    public ResponseEntity<List<LoanApplication>> getAllLoanApplications() {
        return ResponseEntity.ok(loanApplicationService.getAllLoanApplications());
    }

   
    @GetMapping("/{uid}")
    public ResponseEntity<LoanApplication> getLoanApplicationById(@PathVariable Long uid) {
        Optional<LoanApplication> loanApplication = loanApplicationService.getLoanApplicationById(uid);
        return loanApplication.map(ResponseEntity::ok)
                              .orElseGet(() -> ResponseEntity.notFound().build());
    }

    
    @DeleteMapping("/{uid}")
    public ResponseEntity<Void> deleteLoanApplication(@PathVariable Long uid) {
        loanApplicationService.deleteLoanApplication(uid);
        return ResponseEntity.noContent().build();
    }
}

