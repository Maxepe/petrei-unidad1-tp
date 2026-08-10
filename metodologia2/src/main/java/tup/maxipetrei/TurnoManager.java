package tup.maxipetrei;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TurnoManager implements AgendaTurnos {

    private static final String MENSAJE_TURNO_REGISTRADO = "Turno agregado";

    private final List<Turno> turnos = new ArrayList<>();

    @Override
    public Optional<Turno> registrar(SolicitudTurno solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud de turno no puede ser nula");

        if (!solicitud.esValida()) {
            return Optional.empty();
        }

        informarCobertura(solicitud.codigoObraSocial());
        Turno turno = Turno.desdeSolicitudTurno(solicitud);
        turnos.add(turno);
        System.out.println(MENSAJE_TURNO_REGISTRADO);
        return Optional.of(turno);
    }

    @Override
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

    @Override
    public List<Turno> getTurnosRegistrados() {
        return List.copyOf(turnos);
    }
}
