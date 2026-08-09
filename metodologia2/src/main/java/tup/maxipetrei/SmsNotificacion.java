package tup.maxipetrei;

public class SmsNotificacion implements Notificacion {

    private static final String PREFIJO = "Enviando SMS: ";

    @Override
    public void enviar(String mensaje) {
        System.out.println(PREFIJO + mensaje);
    }
}
