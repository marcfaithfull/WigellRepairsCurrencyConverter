package org.example.wigellrepairscurrencyconverter.services;

import org.springframework.stereotype.Service;

@Service
public class CurrencyConverterService {

    public double sekToEuro(double sek){
        return sek * 0.091;
    }
}