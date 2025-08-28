package com.example.LoanDefaultRisk.service;

import com.example.LoanDefaultRisk.model.CreditFeatures;
import com.example.LoanDefaultRisk.repository.CreditFeaturesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditFeaturesService {

    @Autowired
    private CreditFeaturesRepository creditFeaturesRepository;

    
    public CreditFeatures saveCreditFeatures(CreditFeatures creditFeatures) {
        return creditFeaturesRepository.save(creditFeatures);
    }

    
    public List<CreditFeatures> getAllCreditFeatures() {
        return creditFeaturesRepository.findAll();
    }

    public Optional<CreditFeatures> getCreditFeaturesById(Long uid) {
        return creditFeaturesRepository.findById(uid);
    }

    public void deleteCreditFeatures(Long uid) {
        creditFeaturesRepository.deleteById(uid);
    }
}
