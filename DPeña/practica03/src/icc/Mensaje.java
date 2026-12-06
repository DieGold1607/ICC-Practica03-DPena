package icc;

/**
 * Representa un mensaje almacenado en una contestadora telefónica.
 * Guarda el texto del mensaje y si ya fue escuchado o no.
 *
 * @author Diego Alejandro Peña Suárez
 * @version 1.0
 */
public class Mensaje {

    private String contenido;
    private boolean escuchado;

    /**
     * Construye un mensaje con el contenido indicado y marcado como no escuchado.
     *
     * @param contenido el texto del mensaje
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Construye un mensaje vacío y marcado como no escuchado.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    /**
     * Construye un mensaje con el contenido y el estado de lectura indicados.
     *
     * @param contenido el texto del mensaje
     * @param escuchado true si el mensaje ya fue escuchado, false en otro caso
     */
    public Mensaje(String contenido, boolean escuchado) {
        this.contenido = contenido;
        this.escuchado = escuchado;
    }

    /**
     * Obtiene el contenido del mensaje.
     *
     * @return el texto actual del mensaje
     */
    public String obtenerContenido() {
        return contenido;
    }

    /**
     * Asigna un nuevo contenido al mensaje.
     *
     * @param contenido el nuevo texto del mensaje
     */
    public void asignarContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Obtiene el estado de lectura del mensaje.
     *
     * @return true si el mensaje ya fue escuchado, false en otro caso
     */
    public boolean obtenerEscuchado() {
        return escuchado;
    }

    /**
     * Asigna el estado de lectura del mensaje.
     *
     * @param escuchado nuevo estado de lectura del mensaje
     */
    public void asignarEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Devuelve el contenido del mensaje y lo marca como escuchado.
     *
     * @return el texto del mensaje
     */
    public String escuchar() {
        this.escuchado = true;
        return this.contenido;
    }

    /**
     * Verifica si el mensaje ya fue escuchado.
     *
     * @return true si el mensaje fue escuchado, false en otro caso
     */
    public boolean fueEscuchado() {
        return this.escuchado;
    }

    /**
     * Devuelve la representación en cadena del mensaje.
     *
     * @return el contenido del mensaje
     */
    public String toString() {
        return contenido;
    }
}
