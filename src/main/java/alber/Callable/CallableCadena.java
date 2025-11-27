package alber.Callable;

import java.util.concurrent.Callable;

public class CallableCadena implements Callable {
    private String cadena;

    public CallableCadena(String cadena) {
        this.cadena = cadena;
    }

    @Override
    public String call() throws Exception {
        cadena = cadena.toUpperCase();
        return cadena;
    }
}
