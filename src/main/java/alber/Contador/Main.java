package alber.Contador;

public class Main {
    public static void main(String[] args) {
        /*la mayor diferencia, para ejecutarlos primero tenemos que hacer una instancia de la clase que hayamos creado
        * y una vez lo hayamos hecho, tenemos que crear un objeto Thread a la que le pasemos el objeto del runnable*/
        RunnableContador r1 = new RunnableContador("Hilo 1");
        RunnableContador r2 = new RunnableContador("Runnable 2");

        Thread hilo = new Thread(r1);
        Thread hilo2 = new Thread(r2);
        //luego ya iniciamos el hilo como de normal y ya
        hilo.start();
        hilo2.start();
    }

}
