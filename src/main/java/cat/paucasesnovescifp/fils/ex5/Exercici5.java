package cat.paucasesnovescifp.fils.ex5;

import java.util.ArrayList;

public class Exercici5 {
    static final int FILS = 5;
    static final int N = 100000;
    public static void main(String[] args) throws InterruptedException {
        ArrayList<Thread> threads = new ArrayList<>();
        for (int i = 0; i < FILS; i++) {
            Thread inc = new Thread(new Incrementador(N));
            threads.add(inc);
            inc.start();
        }

        for (int i = 0; i < FILS; i++) {
            Thread dec = new Thread(new Decrementador(N));
            threads.add(dec);
            dec.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Fils (incrementadors i decrementadors): "+FILS*2);
        System.out.println("Canvi per fil: "+N);
        System.out.println("Total esperat: 0");

        System.out.println("\nResultat amb sincronització: "+ Comptador.getCompte());
        System.out.println("Resultat sense sincronització: "+ Comptador.getUnsyncCompte());
    }
}
