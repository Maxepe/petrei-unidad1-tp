package tup.maxipetrei;

public class TelegramNotificacion implements Notificacion {

    private static final String PREFIJO = "Enviando Telegram: ";

    @Override
    public void enviar(String mensaje) {
        System.out.println(PREFIJO + mensaje);
    }
}
