package org.example.wigellrepairscurrencyconverter.controller;

import org.example.wigellrepairscurrencyconverter.services.CurrencyConverterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/convert")
public class CurrencyConverterController {
    private final CurrencyConverterService currencyConverterService;

    public CurrencyConverterController(CurrencyConverterService currencyConverterService) {
        this.currencyConverterService = currencyConverterService;
    }

    @GetMapping("/sekToEuro")
    public double sekToEuro(@RequestParam double amount) {
        return currencyConverterService.sekToEuro(amount);
    }
}
