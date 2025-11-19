package es.etg.dam;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Caja {

    @Getter
    private static final int MAX_CLIENTES = 10;
    private boolean hayClientes = false;
    private int numClientes;

    public synchronized void pagar() throws InterruptedException {
        while (hayClientes) {
            wait();
        }

        hayClientes = true;
        System.out.println("Cliente está pagando");
        notify();
    }

    public synchronized void cobrar() throws InterruptedException {
        while (!hayClientes) {
            wait();
        }

        System.out.println("Cobrando al cliente " + (++numClientes));
        hayClientes = false;
        notify();
    }

}
