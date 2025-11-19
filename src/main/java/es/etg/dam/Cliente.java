package es.etg.dam;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Cliente implements Runnable {

    private final Caja caja;

    @Override
    public void run() {
        try {
            caja.pagar();
        } catch (Exception e) {
        }

    }

}
