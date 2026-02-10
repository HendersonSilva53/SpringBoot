package com.henderson.salary_java.services;

import org.springframework.stereotype.Service;

@Service
public class PensionService {

    public double discount(double amount){
        return amount * 0.1;
    }
}
