package com.sample.calculator.operation.subtraction;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SubtractionServiceImpl implements SubtractionService {

    @Override
    public BigDecimal subtract(BigDecimal left, BigDecimal right) {
        // Refuse un opérande manquant, comme pour l'addition
        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }
        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }
        // BigDecimal : calcul exact, sans erreur d'arrondi sur les décimaux
        return left.subtract(right);
    }
}