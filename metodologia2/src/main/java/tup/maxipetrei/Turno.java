package tup.maxipetrei;

public record Turno(
        String nombrePaciente,
        int edad,
        String codigoObraSocial,
        boolean urgente) {

    private static final String SEPARADOR = "-";
    private static final String MARCA_URGENCIA = SEPARADOR + "URGENTE";

    public static Turno desdeSolicitudTurno(SolicitudTurno solicitud) {
        return new Turno(
                solicitud.nombrePaciente(),
                solicitud.edad(),
                solicitud.codigoObraSocial(),
                solicitud.urgente());
    }

    public String codigo() {
        String codigoBase = nombrePaciente + SEPARADOR + edad + SEPARADOR + codigoObraSocial;
        return urgente ? codigoBase + MARCA_URGENCIA : codigoBase;
    }
}
