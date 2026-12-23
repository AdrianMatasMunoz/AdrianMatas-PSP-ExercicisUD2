package cat.paucasesnovescifp.fils.ex4;

import java.util.ArrayList;

public class Exercici4 {
    static final int FILS = 5;
    static final int N = 100000;
    public static void main(String[] args) throws InterruptedException {
        ArrayList<Thread> threads = new ArrayList<>();
        for (int i = 0; i < FILS; i++) {
            Thread inc = new Thread(new Incrementador(N));
            threads.add(inc);
            inc.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Fils: "+FILS);
        System.out.println("Increment per fil: "+N);
        System.out.println("Total esperat: "+(FILS*N));
        
        System.out.println("\nResultat amb sincronització: "+Comptador.getCompte());
        System.out.println("Resultat sense sincronització: "+Comptador.getUnsyncCompte());
    }
}
