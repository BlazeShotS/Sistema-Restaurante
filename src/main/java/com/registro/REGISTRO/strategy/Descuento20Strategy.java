package com.registro.REGISTRO.strategy;

import org.springframework.stereotype.Component;
import com.registro.REGISTRO.repository.DescuentoStrategy;

@Component
public class Descuento20Strategy implements DescuentoStrategy {
    
    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * 0.20;
    }

}
