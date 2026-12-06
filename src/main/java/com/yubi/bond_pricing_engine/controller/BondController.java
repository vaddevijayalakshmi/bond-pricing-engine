
package com.yubi.bond_pricing_engine.controller;

import com.yubi.bond_pricing_engine.model.Bond;
import com.yubi.bond_pricing_engine.service.BondPricingService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@RestController
@RequestMapping("/api/bonds")
public class BondController {

    private final BondPricingService bondPricingService;

    public BondController(BondPricingService bondPricingService) {
        this.bondPricingService = bondPricingService;
    }

    @GetMapping("/test")
    public String test() {
        return "Bond Pricing Engine API is working!";
    }

    @PostMapping("/price")
    public Map<String, Object> calculatePrice(@RequestBody Bond bond) {

        double price = bondPricingService.calculateBondPrice(bond);

        return Map.of(
                "faceValue", bond.getFaceValue(),
                "couponRate", bond.getCouponRate(),
                "marketYield", bond.getMarketYield(),
                "yearsToMaturity", bond.getYearsToMaturity(),
                "paymentsPerYear", bond.getPaymentsPerYear(),
                "bondPrice", price,
                "message", "Bond price calculated successfully"
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleInvalidInput(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest().body(
                Map.of("error", exception.getMessage())
        );
    }
}
