package tup.maxipetrei;

public class PushNotificacion implements Notificacion {

    private static final String PREFIJO = "Enviando push: ";

    @Override
    public void enviar(String mensaje) {
        System.out.println(PREFIJO + mensaje);
    }
}
