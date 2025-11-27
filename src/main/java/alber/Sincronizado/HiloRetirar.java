package alber.Sincronizado;

public class HiloRetirar extends Thread{
    private String nombre;
    private CuentaBanco cuenta;

    public HiloRetirar(String nombre, CuentaBanco cuenta) {
        this.nombre = nombre;
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println(nombre + " Intenta retirar: 20 euros");
                cuenta.retirar(20);
                Thread.sleep(100);
            }
            System.out.println(cuenta.toString());



        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
