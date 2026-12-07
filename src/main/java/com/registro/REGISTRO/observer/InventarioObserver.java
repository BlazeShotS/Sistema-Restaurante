package com.registro.REGISTRO.observer;

import com.registro.REGISTRO.model.Plato;
import org.springframework.stereotype.Component;

@Component
public class InventarioObserver implements StockObserver {

    @Override
    public void actualizar(Plato plato) {
        System.out.println("[INVENTARIO] Plato: " + plato.getNombre());
        System.out.println("Stock actualizado: " + plato.getStock());
    }
}
