package es.etg.dam;

public class App {

    public static final int TOTAL_CLIENTES = 10;

    public static void main(String[] args) {
        Caja caja = new Caja();

        for (int i = 0; i < TOTAL_CLIENTES; i++) {
            Cliente cliente = new Cliente(caja);
            Thread hiloCliente = new Thread(cliente, "Cliente");
            hiloCliente.start();
        }

        Cajero cajero = new Cajero(caja);
        Thread hiloCajero = new Thread(cajero, "Cajero");
        hiloCajero.start();

    }
}
