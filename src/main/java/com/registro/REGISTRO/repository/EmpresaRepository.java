package com.registro.REGISTRO.repository;

import com.registro.REGISTRO.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    Empresa findFirstByOrderByIdEmpresaAsc();
}
