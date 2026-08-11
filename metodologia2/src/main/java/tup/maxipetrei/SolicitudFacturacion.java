package tup.maxipetrei;

import java.util.List;

public record SolicitudFacturacion(
        List<Double> importesDeEstudios,
        boolean promocionVigente,
        boolean tieneObraSocial,
        int cantidadTurnos) {

    private static final int TURNOS_PARA_BONIFICACION = 3;

    public boolean correspondeBonificacionPorVolumen() {
        return cantidadTurnos > TURNOS_PARA_BONIFICACION;
    }
}
