package com.registro.REGISTRO.observer;

import com.registro.REGISTRO.model.Plato;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Component;

@Component
public class StockSubject {

    private final List<StockObserver> observadores;

    public StockSubject(List<StockObserver> observadores) {
        this.observadores = new CopyOnWriteArrayList<>(observadores);
    }

    public void agregarObservador(StockObserver observador) {
        observadores.add(observador);
    }

    public void eliminarObservador(StockObserver observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(Plato plato) {
        for (StockObserver observador : observadores) {
            observador.actualizar(plato);
        }
    }
}
