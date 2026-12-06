package com.registro.REGISTRO.strategy;

import org.springframework.stereotype.Component;

import com.registro.REGISTRO.repository.DescuentoStrategy;

@Component 
public class CalculadoraDescuento {

    private final SinDescuentoStrategy sinDescuentoStrategy;
    private final Descuento10Strategy descuento10Strategy;
    private final Descuento20Strategy descuento20Strategy;

    public CalculadoraDescuento(SinDescuentoStrategy sinDescuentoStrategy, Descuento10Strategy descuento10Strategy, Descuento20Strategy descuento20Strategy) {
        this.sinDescuentoStrategy = sinDescuentoStrategy;
        this.descuento10Strategy = descuento10Strategy;
        this.descuento20Strategy = descuento20Strategy;
    }

    public double calcularDescuento(double subtotal) {

        DescuentoStrategy estrategia;

        if (subtotal > 200) {
            estrategia = descuento20Strategy;
        } else if (subtotal > 100) {
            estrategia = descuento10Strategy;
        } else {
            estrategia = sinDescuentoStrategy;
        }

        return estrategia.calcularDescuento(subtotal);
    }
}
