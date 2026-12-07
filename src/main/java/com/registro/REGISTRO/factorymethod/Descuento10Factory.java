package com.registro.REGISTRO.factorymethod;

import com.registro.REGISTRO.repository.DescuentoStrategy;
import com.registro.REGISTRO.strategy.Descuento10Strategy;
import org.springframework.stereotype.Component;

@Component
public class Descuento10Factory extends DescuentoFactory {

    private final Descuento10Strategy estrategia;

    public Descuento10Factory(Descuento10Strategy estrategia) {
        this.estrategia = estrategia;
    }

    @Override
    public boolean puedeAplicar(double subtotal) {
        return subtotal > 100 && subtotal <= 200;
    }

    @Override
    protected DescuentoStrategy crearEstrategia() {
        return estrategia;
    }
}
