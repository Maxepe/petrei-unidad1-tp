package tup.maxipetrei;

import java.util.List;
import java.util.Optional;

public interface AgendaTurnos {

    Optional<Turno> registrar(SolicitudTurno solicitud);

    void imprimirAgenda();

    List<Turno> getTurnosRegistrados();
}
