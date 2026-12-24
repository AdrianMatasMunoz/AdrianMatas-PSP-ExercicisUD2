package cat.paucasesnovescifp.fils.ex7;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public class Bank {
    public static final Bank singleton = new Bank(100);
    private final ArrayList<Compte> comptes;
    private final ArrayList<Thread> comptesThreads;

    public final ReentrantLock lock;

    public final Random random;

    public Bank(int quantitatComptes) {
        random = new Random();
        comptes = new ArrayList<>();
        comptesThreads = new ArrayList<>();
        for(int i = 0; i < quantitatComptes; i++) {
            Compte curCompte = new Compte(Math.floor(random.nextDouble(50, 200)*100)/100);
            comptes.add(curCompte);
            comptesThreads.add(new Thread(curCompte));
        }

        lock = new ReentrantLock();
    }

    public Compte getRandomCompte(Compte except) {
        int compteIndex = random.nextInt(comptes.size());
        if(comptes.get(compteIndex).getId() == except.getId()) {
            compteIndex++;
            if(compteIndex == comptes.size()) {
                compteIndex = 0;
            }
        }
        return comptes.get(compteIndex);
    }

    public void transfer(Compte compte1, Compte compte2, double quantitat) {
        if(compte1.canTransfer(quantitat)) {
            compte1.transfer(-quantitat);
            compte2.transfer(quantitat);
            System.out.println("S'ha transferit "+quantitat+" euros del compte "+compte1.getId()+" al compte "+compte2.getId()+".");
        } else {
            System.out.println("No s'ha pogut fer la transferencia de "+quantitat+" euros. El compte "+compte1.getId()+" no té suficient saldo.");
        }
    }

    public double getTotalBank() {
        double total = 0;
        for(Compte compte : comptes) {
            total += compte.getSaldo();
        }
        return total;
    }

    public void start() {
        for(Thread compte : comptesThreads) {
            compte.start();
        }
    }

    public void join() throws InterruptedException {
        for(Thread compte : comptesThreads) {
            compte.join();
        }
    }
}
