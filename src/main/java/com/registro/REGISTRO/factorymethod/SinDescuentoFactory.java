package com.registro.REGISTRO.factorymethod;

import com.registro.REGISTRO.repository.DescuentoStrategy;
import com.registro.REGISTRO.strategy.SinDescuentoStrategy;
import org.springframework.stereotype.Component;

@Component
public class SinDescuentoFactory extends DescuentoFactory {

    private final SinDescuentoStrategy estrategia;

    public SinDescuentoFactory(SinDescuentoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    @Override
    public boolean puedeAplicar(double subtotal) {
        return subtotal <= 100;
    }

    @Override
    protected DescuentoStrategy crearEstrategia() {
        return estrategia;
    }
}
