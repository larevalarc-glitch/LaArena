package edu.masanz.da.prog.ut4.la;

/**
 * Clase de utilidad para generar números aleatorios.
 * Solo contiene métodos de clase, por lo que no tiene sentido instanciarla.
 *
 * @author Examen UT4
 * @version 1.0
 */
public class Dado
{
    /** Número de caras del dado estándar. */
    public static final int CARAS = 6;

    /**
     * Constructor privado: evita que se creen objetos de esta clase.
     */
    private Dado()
    {
    }

    /**
     * Devuelve un entero aleatorio en el rango inclusivo [min, max].
     *
     * @param min valor mínimo
     * @param max valor máximo
     * @return número aleatorio entre min y max (ambos incluidos)
     */
    public static int tirarDado(int min, int max)
    {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    /**
     * Sobrecarga: tira un dado estándar de 6 caras.
     *
     * @return número aleatorio entre 1 y 6
     */
    public static int tirarDado()
    {
        return tirarDado(1, CARAS);
    }
}
