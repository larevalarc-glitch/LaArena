package edu.masanz.da.prog.ut4.la;

/**
 * Modela el equipamiento utilizado por un combatiente de La Arena.
 * Cada arma tiene un nombre y un daño base acotado entre 0 y {@link #MAX_DANO}.
 *
 * @author Examen UT4
 * @version 1.0
 */
public class Arma
{
    /** Daño máximo permitido para cualquier arma. */
    public static final int MAX_DANO = 50;

    /** Daño asignado por defecto cuando el valor recibido no es válido. */
    private static final int DANO_POR_DEFECTO = 10;

    private String nombre;
    private int danoBase;

    /**
     * Constructor por defecto: crea una "Daga básica" con daño DANO_POR_DEFECTO.
     */
    public Arma()
    {
        nombre =  "Daga básica";
        danoBase = DANO_POR_DEFECTO;
        // TODO Ejercicio 1.1
    }

    /**
     * Constructor parametrizado.
     * Si el daño no está en el rango [0, MAX_DANO] se asigna el daño por defecto.
     *
     * @param nombre   nombre del arma
     * @param danoBase daño base del arma
     */
    public Arma(String nombre, int danoBase)
    {
        this.nombre = nombre;
        if (danoBase < 0 || danoBase > MAX_DANO){
            this.danoBase = DANO_POR_DEFECTO;
        }else {
            this.danoBase = danoBase;
        }
        // TODO Ejercicio 1.1
    }

    /**
     * Comprueba si un valor de daño está dentro del rango permitido.
     *
     * @param dano valor a comprobar
     * @return true si 0 &lt;= dano &lt;= MAX_DANO
     */
    private boolean esDanoValido(int dano)
    {
        return dano >= 0 && dano <= MAX_DANO;
    }

    /**
     * Calcula el daño de un golpe tirando un dado: el resultado oscila
     * aleatoriamente entre el daño base del arma y {@link #MAX_DANO} (ambos incluidos).
     *
     * @return daño del golpe, en el rango [danoBase, MAX_DANO]
     */
    public int calcularDano()
    {
        // TODO Ejercicio 1.2 (sustituye el return 0)
        return  Dado.tirarDado(danoBase,MAX_DANO);
    }

    /**
     * @return el nombre del arma
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     * @param nombre nuevo nombre del arma
     */
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    /**
     * @return el daño base del arma
     */
    public int getDanoBase()
    {
        return danoBase;
    }

    /**
     * Modifica el daño base solo si está en el rango [0, MAX_DANO].
     * Si el valor no es válido, el daño actual no se modifica.
     *
     * @param danoBase nuevo daño base
     */
    public void setDanoBase(int danoBase)
    {
        if (esDanoValido(danoBase)) {
            this.danoBase = danoBase;
        }
        else {
            System.out.println("Daño no válido (" + danoBase + "). Debe estar entre 0 y " + MAX_DANO + ".");
        }
    }
}
