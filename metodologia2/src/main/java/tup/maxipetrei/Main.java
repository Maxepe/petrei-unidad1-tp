package tup.maxipetrei;

public class Main {
    public static void main(String[] args) {
        var agenda = new TurnoManager();

        var solicitud = new SolicitudTurno("Maximiliano Petrei", 26, "SWISS", true);

        agenda.registrar(solicitud);
        agenda.imprimirAgenda();

        Notificacion notificacion = new EmailNotificacion();
        notificacion.enviar("Su turno fue registrado");
    }
}
