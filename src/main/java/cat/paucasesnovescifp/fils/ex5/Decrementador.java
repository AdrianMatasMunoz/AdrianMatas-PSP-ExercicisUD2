package cat.paucasesnovescifp.fils.ex5;

public class Decrementador implements Runnable {
    private int amount;

    public Decrementador(int amount) {
        this.amount = amount;
    }

    @Override
    public void run() {
        for(int __ = 0; __ < amount; __++) {
            Comptador.decrementarCompte();
            Comptador.chaneCompteUnsync(-1);
        }
    }
}