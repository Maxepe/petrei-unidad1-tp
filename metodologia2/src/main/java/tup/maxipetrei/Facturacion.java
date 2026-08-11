package tup.maxipetrei;

import java.util.Objects;

public class Facturacion {

    private static final double COEFICIENTE_PROMOCION = 0.5;
    private static final double COEFICIENTE_OBRA_SOCIAL = 0.9;
    private static final double BONIFICACION_POR_VOLUMEN = 100;

    public double calcularTotal(SolicitudFacturacion solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud de facturacion no puede ser nula");

        double total = subtotalDeEstudios(solicitud);
        total = aplicarDescuentoDeObraSocial(total, solicitud);
        return aplicarBonificacionPorVolumen(total, solicitud);
    }

    private double subtotalDeEstudios(SolicitudFacturacion solicitud) {
        double subtotal = 0;
        for (double importeEstudio : solicitud.importesDeEstudios()) {
            subtotal += importeConPromocion(importeEstudio, solicitud.promocionVigente());
        }
        return subtotal;
    }

    private double importeConPromocion(double importeEstudio, boolean promocionVigente) {
        return promocionVigente ? importeEstudio * COEFICIENTE_PROMOCION : importeEstudio;
    }

    private double aplicarDescuentoDeObraSocial(double total, SolicitudFacturacion solicitud) {
        return solicitud.tieneObraSocial() ? total * COEFICIENTE_OBRA_SOCIAL : total;
    }

    private double aplicarBonificacionPorVolumen(double total, SolicitudFacturacion solicitud) {
        return solicitud.correspondeBonificacionPorVolumen() ? total - BONIFICACION_POR_VOLUMEN : total;
    }
}
