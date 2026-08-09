package tup.maxipetrei;

public class WhatsappNotificacion implements Notificacion {

    private static final String PREFIJO = "Enviando WhatsApp: ";

    @Override
    public void enviar(String mensaje) {
        System.out.println(PREFIJO + mensaje);
    }
}
