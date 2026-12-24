package cat.paucasesnovescifp.fils.ex6;

public class Consumidor implements Runnable {
    @Override
    public void run() {
        try {
            synchronized (Exercici6.lock) {
                while(true) {
                    while (Exercici6.isBufferEmpty()) {
                        Exercici6.lock.wait();
                    }

                    Integer valor = Exercici6.consumir();
                    System.out.println("S'ha consumit un item de la cua: " + valor);
                    Exercici6.lock.notifyAll();
                    Thread.sleep(1000);
                }
            }
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
