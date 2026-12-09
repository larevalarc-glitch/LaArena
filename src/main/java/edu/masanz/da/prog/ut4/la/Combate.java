package edu.masanz.da.prog.ut4.la;

import java.util.Scanner;

/**
 * Clase ejecutable de "La Arena": enfrenta a dos luchadores
 * en un combate por turnos hasta que uno de los dos cae.
 * El combate se detiene al final de cada turno hasta que el usuario pulsa Intro.
 * En su turno, cada luchador puede beber su poción de vida, cambiar de arma o atacar.
 *
 * @author Examen UT4
 * @version 3.0
 */
public class Combate
{
    /** Por debajo de esta vida el luchador bebe la poción (si le queda). */
    public static final int VIDA_PARA_POCION = 30;

    /** Daño extra que se suma en un golpe crítico. */
    public static final int DANO_CRITICO = 15;

    /**
     * Juega el turno de un luchador:
     * <ul>
     *   <li>Si su vida es menor que {@link #VIDA_PARA_POCION} y le queda poción,
     *       se la bebe y no ataca en este turno.</li>
     *   <li>Si no, tira un dado de 6 caras:
     *     <ul>
     *       <li>Si sale un 1, cambia de arma y después ataca.</li>
     *       <li>Si sale un 6, asesta un golpe crítico (ataque con {@link #DANO_CRITICO} de daño extra).</li>
     *       <li>Con cualquier otro valor, ataca normalmente.</li>
     *     </ul>
     *   </li>
     * </ul>
     *
     * @param atacante luchador que juega el turno
     * @param enemigo  luchador que recibe el ataque
     */
    private static void jugarTurno(Luchador atacante, Luchador enemigo)
    {
        if (atacante.getPuntosVida() < VIDA_PARA_POCION && atacante.getInventario().tienePocionVida()) {
            atacante.tomarPocion();
        }
        else {
            int tirada = Dado.tirarDado();
            if (tirada == 1) {
                atacante.cambiarArma();
                atacante.atacar(enemigo);
            }
            else if (tirada == Dado.CARAS) {
                System.out.println("¡Golpe crítico de " + atacante.getNombre() + "!");
                atacante.atacar(enemigo, DANO_CRITICO);
            }
            else {
                atacante.atacar(enemigo);
            }
        }
    }

    /**
     * Punto de entrada del programa.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args)
    {
        // TODO 1: sustituye null creando las armas:
        //         espada -> "Espada Larga", daño 25
        //         hacha  -> "Hacha de Guerra", daño 35
        //         baston -> "Bastón de Fuego", daño 15
        //         daga   -> "Daga Élfica", daño 20
        Arma espada = new Arma("Espada Larga",25);
        Arma hacha = new Arma("Hacha de Guerra",35);
        Arma baston = new Arma("Baston de Fuego",15);
        Arma daga = new Arma("Daga Élfica",20);

        // TODO 2: sustituye null creando los inventarios:
        //         mochilaThorin  -> la espada (en uso) y el hacha
        //         mochilaGandalf -> el bastón (en uso) y la daga
        Inventario mochilaThorin = new Inventario(espada,hacha);
        Inventario mochilaGandalf = new Inventario(baston,daga);

        // TODO 3: sustituye null creando los luchadores:
        //         thorin  -> "Thorin", 100 de vida, su inventario
        //         gandalf -> "Gandalf", 100 de vida, su inventario
        Luchador thorin = new Luchador("Thorin",100,mochilaThorin);
        Luchador gandalf = new Luchador("Gandalf",100,mochilaGandalf);

        System.out.println("==========================================");
        System.out.println("       BIENVENIDOS A LA ARENA");
        System.out.println("==========================================");
        // TODO 4: sustituye el 0 por el número de luchadores creados
        //         (utiliza el método de clase de Luchador)
        System.out.println("Luchadores en la arena: " + Luchador.getTotalLuchadores());
        System.out.println(thorin.getNombre() + " vs " + gandalf.getNombre());
        System.out.println("------------------------------------------");
        System.out.println(thorin.getNombre() + " lleva en su inventario:");
        thorin.getInventario().mostrarEstado();
        System.out.println(gandalf.getNombre() + " lleva en su inventario:");
        gandalf.getInventario().mostrarEstado();

        Scanner teclado = new Scanner(System.in);
        System.out.println();
        System.out.print("Pulsa Intro para comenzar el combate...");
        teclado.nextLine();

        int turno = 0;
        // TODO 5: sustituye la condición "turno < 0" por la correcta:
        //         el combate continúa mientras los dos luchadores sigan vivos
        while (thorin.estaVivo() && gandalf.estaVivo()) {
        turno++;
            System.out.println("------------- TURNO "+turno+" -------------");
            System.out.println(" ");
            thorin.mostrarEstado();
            System.out.println(" ");
            gandalf.mostrarEstado();
            System.out.println(" ");
            jugarTurno(thorin,gandalf);
            if (gandalf.estaVivo()){
                jugarTurno(gandalf,thorin);
            }
            // TODO 5 (cont.): incrementa el contador de turno, muestra una línea en blanco,
            //         la cabecera del turno con el formato
            //         "------------- TURNO 1 -------------"
            //         y el estado de ambos luchadores seguido de otra línea en blanco


            // TODO 6: Thorin juega su turno contra Gandalf y, solo si Gandalf
            //         sigue vivo, Gandalf juega su turno contra Thorin
            //         (utiliza el método jugarTurno)


            if (thorin.estaVivo() && gandalf.estaVivo()) {
                System.out.println();
                System.out.print("Pulsa Intro para pasar al siguiente turno...");
                teclado.nextLine();
            }
        }

        System.out.println();
        System.out.println("==========================================");
        System.out.println("Estado final tras " + turno + " turnos:");

        // TODO 7: muestra el estado final de ambos luchadores y, a continuación,
        //         el ganador con el formato "¡Thorin es el ganador de La Arena!"
        thorin.mostrarEstado();
        System.out.println(" ");
        gandalf.mostrarEstado();
        System.out.println(" ");
        if (thorin.estaVivo()){
            System.out.println("¡"+thorin.getNombre() + " es el ganador de La Arena!");
        }else {
            System.out.println("¡"+ gandalf.getNombre() + " es el ganador de La Arena!");
        }

        System.out.println("==========================================");
    }
}
