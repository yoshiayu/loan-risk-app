package com.example.loanrisk.controller;

import com.example.loanrisk.entity.Loan;
import com.example.loanrisk.entity.RiskLevel;
import com.example.loanrisk.repository.LoanRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin
public class LoanController {

    private final LoanRepository loanRepository;

    public LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @GetMapping
    public List<Loan> getAll() {
        return loanRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> getOne(@PathVariable Long id) {
        return loanRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public static class UpdateRiskRequest {
        public String riskLevel;
        public String riskComment;
    }

    @PutMapping("/{id}/risk")
    public ResponseEntity<Loan> updateRisk(
            @PathVariable Long id,
            @RequestBody UpdateRiskRequest body
    ) {
        Optional<Loan> opt = loanRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Loan loan = opt.get();
        if (body.riskLevel != null) {
            loan.setRiskLevel(RiskLevel.valueOf(body.riskLevel));
        }
        loan.setRiskComment(body.riskComment);
        Loan saved = loanRepository.save(loan);
        return ResponseEntity.ok(saved);
    }
}
