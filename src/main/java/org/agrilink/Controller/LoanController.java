package org.agrilink.Controller;

import org.agrilink.Entity.LoanRequest;
import org.agrilink.Entity.LoanResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loan")
public class LoanController {

    @PostMapping("/calculate")
    public LoanResponse calculateLoan(@RequestBody LoanRequest req) {
        double P = req.getAmount();
        double r = req.getInterestRate() / 12 / 100; // monthly interest
        int n = req.getYears() * 12;

        double emi = (P * r * Math.pow(1+r, n)) / (Math.pow(1+r, n) - 1);
        double totalPayment = emi * n;
        double totalInterest = totalPayment - P;

        return new LoanResponse(emi, totalPayment, totalInterest);
    }
}
