package alber.Contador;
/*Runnable se hace prácticamente igual que thread, este simplemente se implementa, no se extiende, dejando heredar de otras clases aparte*/
public class RunnableContador implements Runnable{
    private String name;

    public RunnableContador(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 30; i++) {
            try {
                System.out.println("HILO :" + name +  " cuenta el numero: " + i);
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(name + " TERMINÓ LA TAREA");
    }
}
