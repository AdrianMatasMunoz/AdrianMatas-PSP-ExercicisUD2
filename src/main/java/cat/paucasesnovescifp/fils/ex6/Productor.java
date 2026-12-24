package cat.paucasesnovescifp.fils.ex6;

import java.util.Random;

public class Productor implements Runnable {
    private final Random random;

    public Productor() {
        random = new Random();
    }

    @Override
    public void run() {
        try {
            synchronized (Exercici6.lock) {
                while(true) {
                    while (Exercici6.isBufferFull()) {
                        Exercici6.lock.wait();
                    }

                    int valor = random.nextInt(0, 100);
                    Exercici6.produir(valor);
                    System.out.println("S'ha afegit un item de la cua: " + valor);
                    Exercici6.lock.notifyAll();
                    Thread.sleep(1000);
                }
            }
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
