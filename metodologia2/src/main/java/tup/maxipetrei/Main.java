package tup.maxipetrei;

public class Main {
    public static void main(String[] args) {
        var gestorConEmail = new GestorTurnos(new TurnoManager(), new EmailNotificacion());
        var gestorConSms = new GestorTurnos(new TurnoManager(), new SmsNotificacion());
        var gestorConPush = new GestorTurnos(new TurnoManager(), new PushNotificacion());

        var solicitud = new SolicitudTurno("Maximiliano Petrei", 26, "SWISS", true);

        gestorConEmail.registrarTurno(solicitud);
        gestorConSms.registrarTurno(solicitud);
        gestorConPush.registrarTurno(solicitud);

        gestorConEmail.imprimirAgenda();
    }
}
