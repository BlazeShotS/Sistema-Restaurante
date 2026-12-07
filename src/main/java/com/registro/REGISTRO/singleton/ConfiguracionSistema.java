package com.registro.REGISTRO.singleton;

import com.registro.REGISTRO.model.Empresa;

public class ConfiguracionSistema {

    private static final ConfiguracionSistema INSTANCIA = new ConfiguracionSistema();

    private volatile Empresa empresa;
    private final double igv = 0.18;

    private ConfiguracionSistema() {
    }

    public static ConfiguracionSistema getInstancia() {
        return INSTANCIA;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public double getIgv() {
        return igv;
    }
}
