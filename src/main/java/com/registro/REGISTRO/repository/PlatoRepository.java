package com.registro.REGISTRO.repository;

import com.registro.REGISTRO.model.Plato;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlatoRepository extends JpaRepository <Plato,Long> {

    List<Plato> findByStockLessThanEqualOrderByStockAsc(int stockMaximo);
    
}
