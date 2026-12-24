package cat.paucasesnovescifp.fils.ex8;

import java.util.ArrayList;

public class Exercici8 {
    public static final int NUM_FILOSOFS_I_COBERTS = 5;

    public static void main(String[] args) throws InterruptedException {
        ArrayList<Thread> filosofs = new ArrayList<>();
        for(int i = 0; i < NUM_FILOSOFS_I_COBERTS; i++) {
            // Els coberts s'emmagatzemen a Cobert.coberts
            // aqui nomes els esteim inicialitzant pels filosofs.
            new Cobert();
        }

        for(int i = 0; i < NUM_FILOSOFS_I_COBERTS; i++) {
            Thread filosof = new Thread(new Filosof());
            filosofs.add(filosof);
        }

        for(Thread filosof : filosofs) {
            filosof.start();
        }

        for(Thread filosof : filosofs) {
            filosof.join();
        }
    }
}
