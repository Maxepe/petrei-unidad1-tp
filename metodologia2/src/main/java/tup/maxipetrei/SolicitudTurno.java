package tup.maxipetrei;

public record SolicitudTurno(
        String nombrePaciente,
        int edad,
        String codigoObraSocial,
        boolean urgente) {

    private static final int EDAD_MINIMA = 1;

    public boolean esValida() {
        return tienePacienteIdentificado()
                && tieneEdadValida()
                && tieneObraSocialInformada();
    }

    private boolean tienePacienteIdentificado() {
        return nombrePaciente != null && !nombrePaciente.isBlank();
    }

    private boolean tieneEdadValida() {
        return edad >= EDAD_MINIMA;
    }

    private boolean tieneObraSocialInformada() {
        return codigoObraSocial != null && !codigoObraSocial.isBlank();
    }
}
