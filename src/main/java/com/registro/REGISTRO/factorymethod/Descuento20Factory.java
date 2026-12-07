package com.registro.REGISTRO.factorymethod;

import com.registro.REGISTRO.repository.DescuentoStrategy;
import com.registro.REGISTRO.strategy.Descuento20Strategy;
import org.springframework.stereotype.Component;

@Component
public class Descuento20Factory extends DescuentoFactory {

    private final Descuento20Strategy estrategia;

    public Descuento20Factory(Descuento20Strategy estrategia) {
        this.estrategia = estrategia;
    }

    @Override
    public boolean puedeAplicar(double subtotal) {
        return subtotal > 200;
    }

    @Override
    protected DescuentoStrategy crearEstrategia() {
        return estrategia;
    }
}
