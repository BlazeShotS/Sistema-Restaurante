package com.registro.REGISTRO.singleton;

import com.registro.REGISTRO.model.Empresa;
import com.registro.REGISTRO.repository.EmpresaRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ConfiguracionSistemaLoader implements ApplicationRunner {

    private final EmpresaRepository empresaRepository;

    public ConfiguracionSistemaLoader(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        Empresa empresa = empresaRepository.findFirstByOrderByIdEmpresaAsc();
        ConfiguracionSistema.getInstancia().setEmpresa(empresa);
    }
}
