package cat.paucasesnovescifp.fils.ex7;

public class Compte implements Runnable {
    private int id;
    private double saldo;

    private static int nextId = 0;

    public Compte(double saldoInicial) {
        id = nextId++;
        saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean canTransfer(double amount) {
        return saldo >= amount;
    }

    public void transfer(double amount) {
        saldo += amount;
    }

    public int getId() {
        return id;
    }

    @Override
    public void run() {
        Bank.singleton.lock.lock();

        try {
            double amount = Bank.singleton.random.nextDouble(1, 15);
            amount = Math.floor(amount*100)/100;
            Bank.singleton.transfer(
                    this,
                    Bank.singleton.getRandomCompte(this),
                    amount
            );
        } finally {
            Bank.singleton.lock.unlock();
        }
    }
}
