package es.etg.dam;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Cajero implements Runnable {

    private final Caja caja;

    @Override
    public void run() {
        try {
            for (int i = 0; i < App.TOTAL_CLIENTES; i++) {
                caja.cobrar();
                Thread.sleep(500);
            }
        } catch (Exception e) {
        }
    }
}
