package cat.paucasesnovescifp.fils.ex4;

public class Incrementador implements Runnable {
    private int amount;

    public Incrementador(int amount) {
        this.amount = amount;
    }

    @Override
    public void run() {
        for(int __ = 0; __ < amount; __++) {
            Comptador.incrementarCompte();
            Comptador.changeCompteUnsync(1);
        }
    }
}