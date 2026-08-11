package tup.maxipetrei;

import java.util.List;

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

        var facturacion = new Facturacion();

        var solicitudFacturacion = new SolicitudFacturacion(
                List.of(15000.0, 8500.0, 22000.0), true, true, 4);

        System.out.println("Total a facturar: " + facturacion.calcularTotal(solicitudFacturacion));
    }
}
