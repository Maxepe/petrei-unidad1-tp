package tup.maxipetrei;

import java.util.Map;
import java.util.Optional;

public enum TipoCobertura {
    PRIVADA("Paciente premium"),
    ESTATAL("Paciente publico");

    private static final Map<String, TipoCobertura> POR_CODIGO = Map.of(
            "OSDE", PRIVADA,
            "SWISS", PRIVADA,
            "PUBLICA", ESTATAL
    );

    private final String descripcionPaciente;

    TipoCobertura(String descripcionPaciente) {
        this.descripcionPaciente = descripcionPaciente;
    }

    public static Optional<TipoCobertura> porCodigo(String codigoObraSocial) {
        return Optional.ofNullable(POR_CODIGO.get(codigoObraSocial));
    }

    public String descripcionPaciente() {
        return descripcionPaciente;
    }
}
