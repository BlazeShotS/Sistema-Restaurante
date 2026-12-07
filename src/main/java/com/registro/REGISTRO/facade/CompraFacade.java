package com.registro.REGISTRO.facade;

import com.registro.REGISTRO.model.Compra;
import com.registro.REGISTRO.model.CompraDetallePedido;
import com.registro.REGISTRO.model.Empresa;
import com.registro.REGISTRO.model.Plato;
import com.registro.REGISTRO.service.CompraService;
import com.registro.REGISTRO.service.PlatoService;
import com.registro.REGISTRO.singleton.ConfiguracionSistema;
import com.registro.REGISTRO.strategy.CalculadoraDescuento;
import org.springframework.stereotype.Component;

// Facade: coordina la configuración, el descuento, el guardado y la actualización de stock.
@Component
public class CompraFacade {

    private final CompraService compraService;
    private final PlatoService platoService;
    private final CalculadoraDescuento calculadoraDescuento;

    public CompraFacade(CompraService compraService, PlatoService platoService, CalculadoraDescuento calculadoraDescuento) {
        this.compraService = compraService;
        this.platoService = platoService;
        this.calculadoraDescuento = calculadoraDescuento;
    }

    public ResumenCompra procesarCompra(Compra compra) {
        double subtotal = compra.calcularTotal();
        double descuento = calculadoraDescuento.calcularDescuento(subtotal);
        double totalFinal = subtotal - descuento;
        compra.setTotal(totalFinal);

        compraService.finalizarCompra(compra);

        for (CompraDetallePedido detalle : compra.getDetalles()) {
            Plato plato = detalle.getPlato();
            plato.descontarStock(detalle.getCantidad());
            // Esta llamada conserva la notificación de stock del patrón Observer.
            platoService.actualizarProducto(plato);
        }

        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        Empresa empresa = config.getEmpresa();
        double igvIncluido = totalFinal * config.getIgv() / (1 + config.getIgv());

        return new ResumenCompra(
                empresa != null ? empresa.getNombre() : null,
                empresa != null ? empresa.getSiglas() : null,
                empresa != null ? empresa.getRuc() : null,
                igvIncluido
        );
    }

    public static class ResumenCompra {

        private final String nombreRestaurante;
        private final String siglas;
        private final String ruc;
        private final double igv;

        public ResumenCompra(String nombreRestaurante, String siglas, String ruc, double igv) {
            this.nombreRestaurante = nombreRestaurante;
            this.siglas = siglas;
            this.ruc = ruc;
            this.igv = igv;
        }

        public String getNombreRestaurante() {
            return nombreRestaurante;
        }

        public String getSiglas() {
            return siglas;
        }

        public String getRuc() {
            return ruc;
        }

        public double getIgv() {
            return igv;
        }
    }
}
