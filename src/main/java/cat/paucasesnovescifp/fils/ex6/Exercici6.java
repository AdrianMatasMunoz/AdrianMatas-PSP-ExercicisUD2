package cat.paucasesnovescifp.fils.ex6;

import java.util.LinkedList;
import java.util.Queue;

public class Exercici6 {
    public static final int BUFFER_LIMIT = 5;
    private static final Queue<Integer> buffer = new LinkedList<>();

    public static final Object lock = new Object();

    public static synchronized void produir(int valor) {
        buffer.add(valor);
    }

    public static Integer consumir() {
        return buffer.poll();
    }

    public static boolean isBufferFull() {
        return buffer.size() >= BUFFER_LIMIT;
    }

    public static boolean isBufferEmpty() {
        return buffer.isEmpty();
    }

    public static void main(String[] args) throws InterruptedException {
        Thread consumidor = new Thread(new Consumidor());
        Thread productor = new Thread(new Productor());

        consumidor.start();
        productor.start();

        consumidor.join();
        productor.join();
    }
}
