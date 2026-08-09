package tup.maxipetrei;

public class EmailNotificacion implements Notificacion {

    private static final String PREFIJO = "Enviando email: ";

    @Override
    public void enviar(String mensaje) {
        System.out.println(PREFIJO + mensaje);
    }
}
