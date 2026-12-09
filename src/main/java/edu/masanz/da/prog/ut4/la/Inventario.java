package edu.masanz.da.prog.ut4.la;

/**
 * Inventario de un luchador de La Arena.
 * Guarda dos armas (de las cuales una está en uso) y una única poción de vida.
 * La poción solo puede consumirse una vez; la vida que recupera se decide
 * tirando un dado entre {@link #MIN_CURACION} y {@link #MAX_CURACION}.
 *
 * @author Examen UT4
 * @version 2.0
 */
public class Inventario implements Imprimible {
    /**
     * Vida mínima que recupera la poción.
     */
    public static final int MIN_CURACION = 15;

    /**
     * Vida máxima que recupera la poción.
     */
    public static final int MAX_CURACION = 40;

    private Arma arma1;
    private Arma arma2;
    private Arma armaEnUso;
    private boolean tienePocionVida;

    /**
     * Constructor completo. El luchador empieza usando la primera arma
     * y con la poción de vida disponible.
     * Si alguna de las armas es null se sustituye por el arma por defecto.
     *
     * @param arma1 primera arma (la que se usa al principio)
     * @param arma2 segunda arma (de repuesto)
     */
    public Inventario(Arma arma1, Arma arma2) {
        // TODO Ejercicio 2.1
        this.arma1 = armaValida(arma1);
        this.arma2 = armaValida(arma2);
        this.armaEnUso = this.arma1;

    }

    /**
     * Constructor con una sola arma: la segunda será el arma por defecto.
     *
     * @param arma1 primera arma (la que se usa al principio)
     */
    public Inventario(Arma arma1) {
        // TODO Ejercicio 2.1
        this.arma1 = armaValida(arma1);
        this.arma2 = new Arma();
        this.armaEnUso = this.arma1;
    }

    /**
     * Constructor por defecto: dos armas por defecto y la poción disponible.
     */
    public Inventario() {
        // TODO Ejercicio 2.1
        this.arma1 = new Arma();
        this.arma2 = new Arma();
        this.tienePocionVida = true;
    }

    /**
     * Devuelve el arma recibida o, si es null, un arma por defecto.
     *
     * @param arma arma a comprobar
     * @return el arma recibida o una "Daga básica" si era null
     */
    private Arma armaValida(Arma arma) {
        if (arma == null) {
            return new Arma();
        }
        return arma;
    }

    /**
     * Intercambia el arma en uso: si se está usando la primera, pasa a usar
     * la segunda, y viceversa.
     *
     * @return el arma que queda en uso tras el cambio
     */
    public Arma cambiarArma() {
        // TODO Ejercicio 2.2 (sustituye el return null)
        if (armaEnUso == arma1){
            return armaEnUso = arma2;
        }else {
            return armaEnUso = arma1;
        }
    }

    /**
     * Consume la poción de vida, si queda.
     * La cantidad de vida recuperada se obtiene tirando un dado entre
     * {@link #MIN_CURACION} y {@link #MAX_CURACION}.
     * Una vez usada, la poción ya no está disponible.
     *
     * @return vida recuperada, o 0 si ya no quedaba poción
     */
    public int usarPocion() {
        // TODO Ejercicio 2.3 (sustituye el return 0)
        if (tienePocionVida){
           int curacion = Dado.tirarDado(MIN_CURACION,MAX_CURACION);
           return curacion;
        }else {
            return 0;
        }
    }

    /**
     * Muestra las dos armas (marcando la que está en uso con *) y si queda poción.
     *
     * @return
     */
    @Override
    public void mostrarEstado() {
        String pocion;
        if (tienePocionVida) {
            pocion = "Sí";
        } else {
            pocion = "No";
        }
        System.out.println("    Inventario: " + describir(arma1) + " / " + describir(arma2)
                + " | Poción de vida: " + pocion);
    }

    /**
     * Texto con el nombre y daño de un arma, con un * delante si es la que está en uso.
     *
     * @param arma arma a describir
     * @return descripción del arma
     */
    private String describir(Arma arma) {
        String texto = arma.getNombre() + " (" + arma.getDanoBase() + ")";
        if (arma == armaEnUso) {
            texto = "*" + texto;
        }
        return texto;
    }

    /**
     * @return el arma que se está usando
     */
    public Arma getArmaEnUso() {
        return armaEnUso;
    }

    /**
     * @return la primera arma
     */
    public Arma getArma1() {
        return arma1;
    }

    /**
     * Sustituye la primera arma. Si es null se usa el arma por defecto.
     * Si la primera arma era la que estaba en uso, la nueva pasa a estar en uso.
     *
     * @param arma1 nueva primera arma
     */
    public void setArma1(Arma arma1) {
        // TODO Ejercicio 2.4}
        if (arma1 == null) {
            this.arma1 = new Arma();
        } else {
            this.arma1 = armaValida(arma1);
            if (armaEnUso != this.arma2){
                this.armaEnUso = this.arma1;
            }
        }
    }

    /**
     * @return la segunda arma
     */
    public Arma getArma2() {
        return arma2;
    }

    /**
     * Sustituye la segunda arma. Si es null se usa el arma por defecto.
     * Si la segunda arma era la que estaba en uso, la nueva pasa a estar en uso.
     *
     * @param arma2 nueva segunda arma
     */
    public void setArma2(Arma arma2) {
        // TODO Ejercicio 2.4
        if (arma2 == null) {
            this.arma2 = new Arma();
        } else {
            this.arma2 = armaValida(arma2);
            if (armaEnUso != this.arma1){
                this.armaEnUso = this.arma2;
            }
        }
    }

    /**
     * @return true si todavía queda la poción de vida
     */
    public boolean tienePocionVida() {
        return tienePocionVida;
    }
}
