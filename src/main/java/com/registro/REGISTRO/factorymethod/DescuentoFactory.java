package com.registro.REGISTRO.factorymethod;

import com.registro.REGISTRO.repository.DescuentoStrategy;

public abstract class DescuentoFactory {

    public abstract boolean puedeAplicar(double subtotal);

    protected abstract DescuentoStrategy crearEstrategia();

    public double calcularDescuento(double subtotal) {
        return crearEstrategia().calcularDescuento(subtotal);
    }
}
