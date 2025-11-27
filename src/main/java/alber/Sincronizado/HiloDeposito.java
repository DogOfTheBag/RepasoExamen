package alber.Sincronizado;

public class HiloDeposito extends Thread{
    private String nombre;
    private CuentaBanco cuenta;

    public HiloDeposito(String nombre, CuentaBanco cuenta) {
        this.nombre = nombre;
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 6; i++) {
                cuenta.ingresar(10);
                System.out.println(nombre + " Ingresa: 10 euros");
                Thread.sleep(100);
            }
            System.out.println(cuenta.toString());

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
