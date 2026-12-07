package com.registro.REGISTRO.observer;

import com.registro.REGISTRO.model.Plato;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class StockAspect {

    private final StockSubject stockSubject;

    public StockAspect(StockSubject stockSubject) {
        this.stockSubject = stockSubject;
    }

    @AfterReturning(
            pointcut = "execution(* com.registro.REGISTRO.service.PlatoService.actualizarProducto(..)) && args(plato)",
            argNames = "plato"
    )
    public void detectarActualizacion(Plato plato) {
        stockSubject.notificarObservadores(plato);
    }
}
