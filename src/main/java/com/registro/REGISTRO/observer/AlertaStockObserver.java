package com.registro.REGISTRO.observer;

import com.registro.REGISTRO.model.Plato;
import org.springframework.stereotype.Component;

@Component
public class AlertaStockObserver implements StockObserver {

    @Override
    public void actualizar(Plato plato) {
        if (plato.getStock() == 0) {
            System.out.println("[ALERTA] Stock agotado: " + plato.getNombre());
        } else if (plato.getStock() <= 5) {
            System.out.println("[ALERTA] Stock bajo: " + plato.getNombre());
            System.out.println("Quedan solamente " + plato.getStock() + " unidades.");
        }
    }
}
