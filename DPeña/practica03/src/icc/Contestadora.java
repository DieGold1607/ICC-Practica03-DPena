package icc;

import java.util.Scanner;

/**
 * Simula una contestadora telefónica que almacena mensajes en un arreglo,
 * permite escuchar el más reciente o todos los mensajes sin escuchar en el
 * orden en que llegaron.
 *
 * @author Diego Alejandro Peña Suárez
 * @version 1.0
 */
public class Contestadora {

    private Mensaje[] mensajes;
    private int[] ordenLlegada;
    private int contadorLlegada;

    /**
     * Construye una contestadora con capacidad por omisión para 10 mensajes.
     */
    public Contestadora() {
        this(10);
    }

    /**
     * Construye una contestadora con la capacidad indicada.
     * Si la capacidad es menor o igual a cero, se asigna capacidad para 10 mensajes.
     *
     * @param capacidad número máximo de mensajes que puede almacenar la contestadora
     */
    public Contestadora(int capacidad) {
        if (capacidad <= 0) {
            System.out.println("La capacidad debe ser mayor a cero. Se usará una capacidad de 10 mensajes.");
            capacidad = 10;
        }
        this.mensajes = new Mensaje[capacidad];
        this.ordenLlegada = new int[capacidad];
        this.contadorLlegada = 0;
    }

    /**
     * Agrega un mensaje en la primera casilla vacía o ya escuchada de la contestadora.
     * Si no hay espacio disponible, muestra un aviso indicando que está llena.
     *
     * @param mensaje el objeto Mensaje que se desea guardar
     */
    public void agregarMensaje(Mensaje mensaje) {
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = mensaje;
                contadorLlegada++;
                ordenLlegada[i] = contadorLlegada;
                return;
            }
        }
        System.out.println("La Contestadora está llena!");
    }

    /**
     * Muestra y marca como escuchado el mensaje más reciente que no haya sido escuchado.
     * Si no hay mensajes sin escuchar, lo indica en pantalla.
     */
    public void escucharMensaje() {
        int pos = -1;
        int mayor = -1;

        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                if (ordenLlegada[i] > mayor) {
                    mayor = ordenLlegada[i];
                    pos = i;
                }
            }
        }

        if (pos == -1) {
            System.out.println("No hay mensajes sin escuchar");
        } else {
            System.out.println("Mensaje reciente: " + mensajes[pos].escuchar());
        }
    }

    /**
     * Muestra y marca como escuchados todos los mensajes no nulos y sin escuchar,
     * en el orden en que fueron recibidos, e indica cuántos mensajes se leyeron.
     */
    public void escucharMensajes() {
        int leidos = 0;
        int pos = 0;

        while (pos != -1) {
            pos = -1;
            int menor = -1;

            for (int i = 0; i < mensajes.length; i++) {
                if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                    if (pos == -1 || ordenLlegada[i] < menor) {
                        menor = ordenLlegada[i];
                        pos = i;
                    }
                }
            }

            if (pos != -1) {
                leidos++;
                System.out.println("Mensaje " + leidos + ": " + mensajes[pos].escuchar());
            }
        }

        if (leidos == 0) {
            System.out.println("No hay mensajes");
        } else {
            System.out.println(leidos + " mensaje(s) escuchados");
        }
    }

    /**
     * Método principal que ejecuta el menú interactivo de la contestadora.
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        String opcion = "";

        do {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = in.nextLine().trim();

            if (opcion.equals("1")) {
                System.out.print("\nIntroduce Mensaje --> ");
                String texto = in.nextLine();
                Mensaje nuevoMensaje = new Mensaje(texto);
                contestadora.agregarMensaje(nuevoMensaje);
                System.out.println();
            } else if (opcion.equals("2")) {
                System.out.println();
                contestadora.escucharMensaje();
                System.out.println();
            } else if (opcion.equals("3")) {
                System.out.println();
                contestadora.escucharMensajes();
                System.out.println();
            } else if (!opcion.equals("4")) {
                System.out.println("\nOpción no válida. Intenta de nuevo.\n");
            }
        } while (!opcion.equals("4"));

        in.close();
    }
}
