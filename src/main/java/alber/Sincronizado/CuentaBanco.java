package alber.Sincronizado;

public class CuentaBanco{
    private int saldo;

    public CuentaBanco(int saldo) {
        this.saldo = saldo;
    }
//metodos sincronizados para que la variable del saldo no se pise entre ejecuciones
    public synchronized void retirar(int cantidad){
        if(cantidad > saldo){
            System.out.println("No tienes saldo suficiente");
            return;
        }
        int nuevoSaldo = saldo - cantidad;
        setSaldo(nuevoSaldo);
    }

    public synchronized void ingresar(int cantidad){
        int nuevoSaldo = saldo + cantidad;
        setSaldo(nuevoSaldo);
    }

    public int comprobarSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "CuentaBanco{" +
                "saldo=" + saldo +
                '}';
    }
}
