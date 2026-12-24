package cat.paucasesnovescifp.fils.ex7;

public class Exercici7 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Total banc: "+Bank.singleton.getTotalBank());
        Bank.singleton.start();
        Bank.singleton.join();
        System.out.println("Total banc: "+Bank.singleton.getTotalBank());
    }
}
