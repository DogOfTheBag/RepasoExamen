package alber.Sincronizado;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        HiloDeposito h1 = new HiloDeposito("Alberto", new CuentaBanco(0));
        HiloRetirar h2 = new HiloRetirar("Pepe", new CuentaBanco(60));
        HiloRetirar h3 = new HiloRetirar("José", new CuentaBanco(400));

        h1.start();
        h2.start();
        h3.start();

        h1.join();
        h2.join();
        h3.join();
    }
}
