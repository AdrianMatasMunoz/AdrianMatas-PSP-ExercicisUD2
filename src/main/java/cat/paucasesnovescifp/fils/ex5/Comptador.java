package cat.paucasesnovescifp.fils.ex5;

public class Comptador {
    private static int compte = 0;
    private static int unsyncCompte = 0;

    private static synchronized void changeCompte(int amount) {
        compte += amount;
    }

    public static void chaneCompteUnsync(int amount) {
        unsyncCompte += amount;
    }

    public static synchronized void incrementarCompte() {
        changeCompte(1);
    }

    public static synchronized void decrementarCompte() {
        changeCompte(-1);
    }

    public static synchronized int getCompte() {
        return compte;
    }

    public static synchronized int getUnsyncCompte() {
        return unsyncCompte;
    }
}
