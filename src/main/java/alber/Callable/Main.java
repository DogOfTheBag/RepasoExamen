package alber.Callable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /*Creamos un executor service que nos haga la cantidad de hilos dependiendo del número de argumentos
        * USANDO Executors.newFixedThreadPool(el numero de hilos)*/
        ExecutorService executor = Executors.newFixedThreadPool(args.length);
        //hacemos una lista de futuros para retornar todos los valores aunque creo que aqui no haria falta
        List<Future<String>> futuros = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            /*creamos un objeto CallableCadena, lo subimos al pool de hilos con el futuro y executor.submit(tarea)
            * y añadimos el futuro a la lista*/
            CallableCadena c = new CallableCadena(args[i]);
            Future<String> futuro = executor.submit(c);
            //aqui puedes hacer System.out.println(futuro.get()); y es lo mismo que imprimir toda la lista despues.
            futuros.add(futuro);
        }
        /*retornamos el valor del futuro que nos devuelve el callable con .get()*/
        System.out.println("Palabras convertidas a mayusculas:");
        for (Future<String> futuro : futuros) {
            System.out.println(futuro.get());
        }
        //QUE NO SE OLVIDE EL CLOSE DEL EXECUTOR SERVICE
        executor.close();
    }
}
