package edu.masanz.da.prog.ut4.la;

/**
 * Representa a cualquier personaje que puede combatir en La Arena.
 * Cada luchador tiene un nombre, unos puntos de vida y un inventario (composición)
 * con dos armas y una poción de vida.
 *
 * @author Examen UT4
 * @version 2.0
 */
public class Luchador implements Imprimible
{
    /** Contador de luchadores creados (miembro de clase). */
    private static int totalLuchadores = 0;

    private String nombre;
    private int puntosVida;
    private Inventario inventario;

    /**
     * Constructor completo.
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     * @param inventario inventario del luchador (si es null se crea uno por defecto)
     */
    public Luchador(String nombre, int puntosVida, Inventario inventario)
    {
        // TODO Ejercicio 3.1
        this.nombre = nombre;
        this.puntosVida=0;
        setPuntosVida(puntosVida);
        if (inventario == null){
            this.inventario = new Inventario();
        }else {
            this.inventario = inventario;
        }
        totalLuchadores++;
    }

    /**
     * Constructor sobrecargado: crea un luchador con un inventario por defecto
     * (dos armas por defecto y la poción de vida).
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     */
    public Luchador(String nombre, int puntosVida)
    {
        // TODO Ejercicio 3.1
        this.nombre = nombre;
        if (puntosVida < 0){
            this.puntosVida = 0;
        }else{
            this.puntosVida = puntosVida;
        }
        this.inventario = new Inventario();
        totalLuchadores++;
    }

    /**
     * Constructor sobrecargado: crea un luchador con un inventario nuevo
     * formado por las dos armas recibidas.
     *
     * @param nombre     nombre del luchador
     * @param puntosVida puntos de vida iniciales (si son negativos se ajustan a 0)
     * @param arma1      arma con la que empieza a luchar
     * @param arma2      arma de repuesto
     */
    public Luchador(String nombre, int puntosVida, Arma arma1, Arma arma2)
    {
        // TODO Ejercicio 3.1
        this.nombre = nombre;
        if (puntosVida < 0){
            this.puntosVida = 0;
        }else{
            this.puntosVida = puntosVida;
        }
        this.inventario = new Inventario(arma1,arma2);
        totalLuchadores++;
    }

    /**
     * Resta la cantidad indicada a los puntos de vida (la vida nunca baja de 0)
     * y muestra la vida que le queda al luchador.
     *
     * @param cantidad daño recibido
     */
    public void recibirDano(int cantidad)
    {
        // TODO Ejercicio 3.2
        setPuntosVida(getPuntosVida() - cantidad);
        System.out.println(getNombre() + " recibe " + cantidad + " de daño. Vida restante: " +getPuntosVida()+".");
    }

    /**
     * @return true si el luchador conserva puntos de vida
     */
    public boolean estaVivo()
    {
        // TODO Ejercicio 3.2 (sustituye el return false)
        if (getPuntosVida() > 0){
            return true;
        }else{
            return false;
        }
    }

    /**
     * Ataca a un enemigo con el daño calculado por el arma en uso (tirada de dado).
     *
     * @param enemigo luchador que recibe el ataque
     */
    public void atacar(Luchador enemigo)
    {
        // TODO Ejercicio 3.3
        int ataque = Dado.tirarDado(inventario.getArmaEnUso().getDanoBase(),Arma.MAX_DANO);
        enemigo.setPuntosVida(getPuntosVida() - ataque);
        System.out.println(getNombre() + " ataca a " + enemigo.getNombre()+ " con " + inventario.getArmaEnUso() + "(" + ataque + " de daño).");
    }

    /**
     * Ataque sobrecargado: ataca al enemigo sumando un daño extra
     * al daño calculado por el arma en uso (tirada de dado).
     *
     * @param enemigo   luchador que recibe el ataque
     * @param danoExtra daño adicional que se suma al del arma
     */
    public void atacar(Luchador enemigo, int danoExtra)
    {
        // TODO Ejercicio 3.3
        int ataque = Dado.tirarDado(inventario.getArmaEnUso().getDanoBase(),Arma.MAX_DANO);
        enemigo.setPuntosVida(getPuntosVida() - ataque);
        System.out.println(getNombre() + " ataca a " + enemigo.getNombre()+ " con " + inventario.getArmaEnUso() + "(" + ataque + "+" + danoExtra + (ataque+danoExtra) + "de daño).");
    }

    /**
     * Cambia el arma en uso por la otra arma del inventario y lo anuncia.
     */
    public void cambiarArma()
    {
        // TODO Ejercicio 3.4
        inventario.cambiarArma();
        System.out.println(getNombre()+ " cambia de arma y empuña" + inventario.getArmaEnUso() + "(daño " + inventario.getArmaEnUso().getDanoBase()+")");
    }

    /**
     * Bebe la poción de vida del inventario, si queda, y suma a los puntos de vida
     * lo que indique la tirada del dado. Si ya no queda poción, lo avisa.
     */
    public void tomarPocion()
    {
        // TODO Ejercicio 3.4
        if (inventario.tienePocionVida()){
            int heal = inventario.usarPocion();
            System.out.println(getNombre()+ " bebe la poción de vida y recupera " + heal + " puntos de vida (vida: " + getPuntosVida()+").");
        }else{
            System.out.println(getNombre() + " busca en su inventario, pero ya no le queda poción de vida.");
        }
    }

    /**
     * Muestra el nombre, los puntos de vida y el arma en uso del luchador
     * y, en la línea siguiente, el contenido de su inventario.
     *
     * @return
     */
    // TODO Ejercicio 3.5 (no olvides la anotación adecuada)
    public void mostrarEstado()
    {
        System.out.printf("%s | Vida: %d | Arma: %s (daño %d)\n" +
                "    Inventario: *%s (%d) / %s (%d) | Poción de vida: %s",
                getNombre(),getPuntosVida(),inventario.getArmaEnUso().getNombre(),
                inventario.getArmaEnUso().getDanoBase(),inventario.getArma1().getNombre(),
                inventario.getArma1().getDanoBase(),inventario.getArma2().getNombre(),
                inventario.getArma2().getDanoBase(),inventario.tienePocionVida()? "Si":"No");
        // TODO Ejercicio 3.5
    }

    /**
     * @return número total de luchadores creados
     */
    public static int getTotalLuchadores()
    {
        return totalLuchadores;
    }

    /**
     * @return el nombre del luchador
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     * @param nombre nuevo nombre del luchador
     */
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    /**
     * @return los puntos de vida actuales
     */
    public int getPuntosVida()
    {
        return puntosVida;
    }

    /**
     * Establece los puntos de vida. Los valores negativos se ajustan a 0.
     *
     * @param puntosVida nuevos puntos de vida
     */
    public void setPuntosVida(int puntosVida)
    {
        if (puntosVida < 0) {
            this.puntosVida = 0;
        }
        else {
            this.puntosVida = puntosVida;
        }
    }

    /**
     * @return el inventario del luchador
     */
    public Inventario getInventario()
    {
        return inventario;
    }

    /**
     * Cambia el inventario. Si se recibe null, se crea un inventario por defecto.
     *
     * @param inventario nuevo inventario
     */
    public void setInventario(Inventario inventario)
    {
        if (inventario != null) {
            this.inventario = inventario;
        }
        else {
            this.inventario = new Inventario();
        }
    }
}
