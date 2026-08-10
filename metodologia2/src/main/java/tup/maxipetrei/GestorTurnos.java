package tup.maxipetrei;

import java.util.Objects;
import java.util.Optional;

public class GestorTurnos {

    private static final String PLANTILLA_CONFIRMACION = "Turno confirmado: ";

    private final AgendaTurnos agenda;
    private final Notificacion notificacion;

    public GestorTurnos(AgendaTurnos agenda, Notificacion notificacion) {
        this.agenda = Objects.requireNonNull(agenda, "La agenda no puede ser nula");
        this.notificacion = Objects.requireNonNull(notificacion, "La notificacion no puede ser nula");
    }

    public Optional<Turno> registrarTurno(SolicitudTurno solicitud) {
        Optional<Turno> turnoRegistrado = agenda.registrar(solicitud);
        turnoRegistrado.ifPresent(turno -> notificacion.enviar(mensajeConfirmacion(turno)));
        return turnoRegistrado;
    }

    public void imprimirAgenda() {
        agenda.imprimirAgenda();
    }

    private String mensajeConfirmacion(Turno turno) {
        return PLANTILLA_CONFIRMACION + turno.codigo();
    }
}
