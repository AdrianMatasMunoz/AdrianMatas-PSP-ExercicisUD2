package cat.paucasesnovescifp.fils.ex8;

import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

public class Cobert {
    private static final ArrayList<Cobert> coberts = new ArrayList<>();
    private static int nextId = 0;

    private int id;
    public final ReentrantLock lock;

    public Cobert() {
        id = nextId++;
        lock = new ReentrantLock();

        coberts.add(this);
    }

    public static Cobert getCobertById(int cobertId) {
        return coberts.get(cobertId);
    }

    public static int getCobertAmount() {
        return coberts.size();
    }

    public int getId() {
        return id;
    }
}
