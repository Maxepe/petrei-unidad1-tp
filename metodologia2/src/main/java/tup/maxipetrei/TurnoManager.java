package tup.maxipetrei;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TurnoManager {

    private static final String MENSAJE_TURNO_REGISTRADO = "Turno agregado";

    private final List<Turno> turnos = new ArrayList<>();

    public void registrar(SolicitudTurno solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud de turno no puede ser nula");

        if (!solicitud.esValida()) {
            return;
        }

        informarCobertura(solicitud.codigoObraSocial());
        turnos.add(Turno.desdeSolicitudTurno(solicitud));
        System.out.println(MENSAJE_TURNO_REGISTRADO);
    }

    public void imprimirAgenda() {
        for (Turno turno : turnos) {
            System.out.println(turno.codigo());
        }
    }

    private void informarCobertura(String codigoObraSocial) {
        TipoCobertura.porCodigo(codigoObraSocial)
                .map(TipoCobertura::descripcionPaciente)
                .ifPresent(System.out::println);
    }

    public List<Turno> getTurnosRegistrados() {
        return List.copyOf(turnos);
    }
}
