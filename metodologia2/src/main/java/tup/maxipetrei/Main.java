package tup.maxipetrei;

public class Main {
    public static void main(String[] args) {
        var turnoManager = new TurnoManager();
        turnoManager.procesar("aaa", 51, "OSDE", true);
        turnoManager.mostrar();
    }
}
