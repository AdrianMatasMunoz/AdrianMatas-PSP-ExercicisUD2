package cat.paucasesnovescifp.fils.ex8;

import java.util.ArrayList;

public class Filosof implements Runnable {
    private static int nextId = 0;

    private int id;
    private boolean satisfied;

    private final Cobert cobertDeAltreFilosof;
    private final Cobert cobertEsquerra;
    private final Cobert cobertDreta;

    public Filosof() {
        id = nextId++;
        satisfied = false;

        cobertEsquerra = Cobert.getCobertById(id);
        cobertDreta = Cobert.getCobertById((id+1 >= Cobert.getCobertAmount()) ? 0 : id+1);
        cobertDeAltreFilosof = Cobert.getCobertById((id-1 < 0) ? Cobert.getCobertAmount()-1 : id-1);
    }

    public int getId() {
        return id;
    }

    public boolean isSatisfied() {
        return satisfied;
    }

    @Override
    public void run() {
        try {
            while (!satisfied) {
                if (!cobertEsquerra.lock.isLocked() && !cobertDeAltreFilosof.lock.isLocked() && !cobertDreta.lock.isLocked()) {
                    cobertEsquerra.lock.lock();
                    cobertDreta.lock.lock();
                    try {
                        satisfied = true;
                        System.out.println("Filosof "+id+" satisfet.");
                    } finally {
                        cobertEsquerra.lock.unlock();
                        cobertDreta.lock.unlock();
                    }
                }
                Thread.sleep(1000);
            }
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
