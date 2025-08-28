package com.example.LoanDefaultRisk.controller;

import com.example.LoanDefaultRisk.model.CreditFeatures;
import com.example.LoanDefaultRisk.service.CreditFeaturesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/credit-features")
public class CreditFeaturesController {

    @Autowired
    private CreditFeaturesService creditFeaturesService;

    // ➡️ Ajouter une nouvelle CreditFeature
    @PostMapping
    public ResponseEntity<CreditFeatures> createCreditFeatures(@RequestBody CreditFeatures creditFeatures) {
        CreditFeatures saved = creditFeaturesService.saveCreditFeatures(creditFeatures);
        return ResponseEntity.ok(saved);
    }

    // ➡️ Récupérer toutes les CreditFeatures
    @GetMapping
    public ResponseEntity<List<CreditFeatures>> getAllCreditFeatures() {
        return ResponseEntity.ok(creditFeaturesService.getAllCreditFeatures());
    }

    // ➡️ Récupérer par ID
    @GetMapping("/{uid}")
    public ResponseEntity<CreditFeatures> getCreditFeaturesById(@PathVariable Long uid) {
        Optional<CreditFeatures> creditFeatures = creditFeaturesService.getCreditFeaturesById(uid);
        return creditFeatures.map(ResponseEntity::ok)
                             .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ➡️ Supprimer par ID
    @DeleteMapping("/{uid}")
    public ResponseEntity<Void> deleteCreditFeatures(@PathVariable Long uid) {
        creditFeaturesService.deleteCreditFeatures(uid);
        return ResponseEntity.noContent().build();
    }
}
