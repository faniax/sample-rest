package com.sample.calculator.operation.subtraction;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SubtractionServiceImpl implements SubtractionService {

    @Override
    public BigDecimal subtract(BigDecimal left, BigDecimal right) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}