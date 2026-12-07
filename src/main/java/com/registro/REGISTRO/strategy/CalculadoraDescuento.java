package com.registro.REGISTRO.strategy;

import com.registro.REGISTRO.factorymethod.DescuentoFactory;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CalculadoraDescuento {

    private final List<DescuentoFactory> descuentoFactories;

    public CalculadoraDescuento(List<DescuentoFactory> descuentoFactories) {
        this.descuentoFactories = descuentoFactories;
    }

    public double calcularDescuento(double subtotal) {
        DescuentoFactory factory = descuentoFactories.stream()
                .filter(descuentoFactory -> descuentoFactory.puedeAplicar(subtotal))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No se encontró una fábrica de descuento aplicable"));

        return factory.calcularDescuento(subtotal);
    }
}