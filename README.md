# Examen Práctico UT4 – Programación Orientada a Objetos
## "La Arena" – Duelo 1 vs 1

**Módulo:** Programación (1º DAM/DAW)
**Duración:** 2 horas
**Entorno:** Java 25

---

## Instrucciones generales

1. Descarga y abre el proyecto **`La Arena`** que se te proporciona.
2. El proyecto ya contiene todas las clases. Algunas están **completas** y otras tienen métodos **vacíos o incompletos** que tú debes programar.
3. **No puedes modificar** las cabeceras (nombre, parámetros, tipo devuelto, visibilidad) de los métodos ni de los constructores, ni los atributos ya declarados.
4. **No se permite** el uso de arrays, `ArrayList` ni ninguna otra colección.
5. Puedes (y debes) **reutilizar** los métodos que ya están implementados (getters, setters, métodos privados de validación, otros constructores…). Repetir código que ya existe penaliza.
6. El proyecto **debe compilar**. Un ejercicio que no compila se calificará con 0 puntos. Si no sabes terminar un método, déjalo compilando aunque esté incompleto.
7. Los mensajes por pantalla deben respetar el formato indicado en este enunciado.
8. Al finalizar, comprime la carpeta del proyecto con el nombre `Apellido1_Apellido2_Nombre_UT4.zip` y entrégala en la plataforma.

---

## Descripción del juego

"La Arena" es un juego de consola por turnos en el que se enfrentan dos **luchadores**. Cada luchador lleva un **Inventario** (composición) con **dos armas**, de las que usa una en cada momento, y una **poción de vida** que solo puede beber una vez. En cada turno, un luchador puede beber la poción, cambiar de arma, atacar o asestar un golpe crítico. El combate se repite turno a turno hasta que uno de los dos se queda sin puntos de vida.

### Diagrama de clases

![Diagrama de clases de La Arena](./doc/La_Arena.svg)

### Clases que ya están completas (no hay que tocarlas)

| Clase | Contenido |
|-------|-----------|
| `Imprimible` | Interfaz con el método `void mostrarEstado()`. |
| `Dado` | Clase de utilidad con métodos `static` para generar números aleatorios. **No hay que programarla, pero sí entenderla** para usarla en los ejercicios 1.2, 2.3 y 4.1. |
| `Arma` | Constantes, método privado `esDanoValido(int)`, getters y setters. |
| `Inventario` | Constantes, método privado `armaValida(Arma)`, `mostrarEstado`, método privado `describir(Arma)`, getters y `tienePocionVida()`. |
| `Luchador` | Atributo `static totalLuchadores`, `getTotalLuchadores`, getters y setters (incluidos `setPuntosVida` y `setInventario`). |
| `Combate` | Constantes `VIDA_PARA_POCION` y `DANO_CRITICO` y la estructura del `main` (cabeceras, `Scanner` y pausas). |

---

## Ejercicio 1 – Clase `Arma` (1,5 puntos)

La clase tiene los atributos privados `nombre` (`String`) y `danoBase` (`int`), la constante pública `MAX_DANO = 50` y la constante privada `DANO_POR_DEFECTO = 10`.

### 1.1. Constructores (1 punto)

* **`public Arma()`** – Constructor por defecto. Crea un arma con nombre `"Daga básica"` y daño `DANO_POR_DEFECTO`.
* **`public Arma(String nombre, int danoBase)`** – Constructor con parámetros. Debe utilizar `this` para distinguir los atributos de los parámetros. Si `danoBase` **no** está en el rango `[0, MAX_DANO]`, se asignará `DANO_POR_DEFECTO`. Para la comprobación utiliza el método privado `esDanoValido(int)` que ya está hecho.

> Usa siempre las constantes, **nunca** escribas directamente los números `10` o `50`.

### 1.2. Método `calcularDano()` (0,5 puntos)

Para que los combates no sean siempre iguales, cada golpe hace un daño aleatorio obtenido tirando un dado.

* **`public int calcularDano()`** – Devuelve el daño de un golpe. El valor debe oscilar aleatoriamente entre el **daño base** del arma y el daño máximo permitido **`MAX_DANO`** (ambos incluidos), según lo que salga en el dado.
  * Ejemplo: con la "Espada Larga" (daño base 25) cada golpe hará entre 25 y 50 de daño.

Para generar el número aleatorio **debes usar la clase `Dado`**, que ya está hecha. Lee su código y su documentación para responder antes a estas preguntas (no hay que entregarlas, pero te ayudarán):
* ¿Por qué no se puede hacer `new Dado()`? ¿Cómo se llama entonces a sus métodos?
* ¿Qué diferencia hay entre los dos métodos `tirarDado`? ¿Qué concepto de la POO representan?
* ¿Cuál de los dos te permite obtener un valor en el rango que necesitas?

> No uses `Math.random()` directamente en `Arma`: reutiliza la clase `Dado`.

---

## Ejercicio 2 – Clase `Inventario` (2,5 puntos)

`Inventario` guarda el equipamiento de un luchador e implementa `Imprimible`. Tiene:

* Las constantes públicas `MIN_CURACION = 15` y `MAX_CURACION = 40`.
* Los atributos privados `arma1`, `arma2` y `armaEnUso` (los tres de tipo `Arma`) y `tienePocionVida` (`boolean`).
* `armaEnUso` **no es un arma distinta**: siempre es una referencia al mismo objeto que `arma1` o que `arma2`.

### 2.1. Constructores (0,75 puntos)

| Constructor | Descripción |
|-------------|-------------|
| `public Inventario(Arma arma1, Arma arma2)` | Guarda las dos armas, el arma en uso es `arma1` y la poción está disponible (`true`). Si alguna de las armas recibidas es `null` se sustituye por el arma por defecto: utiliza el método privado `armaValida(Arma)`, que ya está hecho. |
| `public Inventario(Arma arma1)` | La segunda arma es el **arma por defecto** ("Daga básica"). |
| `public Inventario()` | Las **dos** armas son armas por defecto. |

> Los constructores segundo y tercero **deben reutilizar el primero** mediante `this(...)`. No repitas su código.

### 2.2. `public Arma cambiarArma()` (0,5 puntos)

Intercambia el arma en uso: si se está usando `arma1`, pasa a usarse `arma2`, y viceversa. Devuelve el arma que queda en uso tras el cambio.

> Para saber qué arma se está usando compara **referencias** con `==`: lo que quieres saber es si `armaEnUso` y `arma1` apuntan al **mismo objeto**.

### 2.3. `public int usarPocion()` (0,5 puntos)

* Si queda poción, la consume (deja de estar disponible) y devuelve la vida que recupera, que es un número aleatorio entre `MIN_CURACION` y `MAX_CURACION` (ambos incluidos) obtenido con la clase **`Dado`**.
* Si ya no queda poción, devuelve `0`.

### 2.4. `setArma1(Arma arma1)` y `setArma2(Arma arma2)` (0,75 puntos)

Sustituyen la primera y la segunda arma, respectivamente. Si el arma recibida es `null` se guarda el arma por defecto (reutiliza `armaValida`).

**Cuidado:** si el arma que se sustituye era la que estaba **en uso**, la nueva arma debe pasar a estar en uso. Si no, `armaEnUso` seguiría apuntando a un arma que ya no está en el inventario.

> Ejemplo: el inventario tiene `Espada` (en uso) y `Hacha`. Tras `setArma1(lanza)`, el inventario tiene `Lanza` (en uso) y `Hacha`. Si en cambio se hace `setArma2(lanza)`, tiene `Espada` (en uso) y `Lanza`.

---

## Ejercicio 3 – Clase `Luchador` (3,5 puntos)

La clase implementa `Imprimible` y tiene los atributos privados `nombre` (`String`), `puntosVida` (`int`) e `inventario` (`Inventario`), y el atributo de clase `totalLuchadores`, que cuenta cuántos luchadores se han creado.

### 3.1. Constructores (0,75 puntos)

| Constructor | Descripción |
|-------------|-------------|
| `public Luchador(String nombre, int puntosVida, Inventario inventario)` | Inicializa los tres atributos e incrementa `totalLuchadores`. Los puntos de vida negativos se ajustan a 0 (reutiliza `setPuntosVida`) y si el inventario es `null` se crea uno por defecto (reutiliza `setInventario`). |
| `public Luchador(String nombre, int puntosVida)` | El luchador lleva un **inventario por defecto**. |
| `public Luchador(String nombre, int puntosVida, Arma arma1, Arma arma2)` | El luchador lleva un **inventario nuevo** con las dos armas recibidas. |

> Los constructores segundo y tercero **deben reutilizar el primero** mediante `this(...)`. Así el contador `totalLuchadores` solo se incrementa en un sitio.

### 3.2. `recibirDano(int cantidad)` y `estaVivo()` (0,5 puntos)

* **`public void recibirDano(int cantidad)`** – Resta `cantidad` a los puntos de vida, que **nunca** pueden quedar por debajo de 0 (reutiliza `setPuntosVida`, que ya hace esa comprobación). Después muestra (observa los dos espacios iniciales):
  ```
    Gandalf recibe 49 de daño. Vida restante: 51.
  ```
* **`public boolean estaVivo()`** – Devuelve `true` si al luchador le quedan puntos de vida.

### 3.3. Métodos `atacar` (0,75 puntos)

Ambos atacan con el **arma en uso** del inventario. El daño del golpe se calcula **una sola vez** con `calcularDano()` y se guarda en una variable local.

* **`public void atacar(Luchador enemigo)`** – Muestra el mensaje y hace que el enemigo reciba el daño (invocando el método adecuado **del enemigo**):
  ```
  Thorin ataca a Gandalf con Espada Larga (26 de daño).
  ```
* **`public void atacar(Luchador enemigo, int danoExtra)`** – **Sobrecarga**. El daño total es el del arma **más** `danoExtra`. Muestra primero el daño del arma, después el extra y por último el total:
  ```
  Thorin ataca a Gandalf con Espada Larga (34 + 15 = 49 de daño).
  ```

> Si llamas dos veces a `calcularDano()` (una para el mensaje y otra para el daño), obtendrás dos números distintos y el mensaje no coincidirá con el daño real.

### 3.4. `cambiarArma()` y `tomarPocion()` (1 punto)

* **`public void cambiarArma()`** (0,25 puntos) – Cambia de arma utilizando el inventario y muestra el arma que queda en uso:
  ```
  Thorin cambia de arma y empuña Hacha de Guerra (daño 35).
  ```
* **`public void tomarPocion()`** (0,75 puntos):
  * Si al luchador le queda poción, la usa y suma a sus puntos de vida la cantidad que devuelve `usarPocion()` (reutiliza los métodos que ya existen). Después muestra:
    ```
    Gandalf bebe la poción de vida y recupera 26 puntos de vida (vida: 51).
    ```
  * Si no le queda, muestra:
    ```
    Gandalf busca en su inventario, pero ya no le queda poción de vida.
    ```

### 3.5. `public void mostrarEstado()` (0,5 puntos)

Implementación del método de la interfaz `Imprimible`. Debe llevar la anotación correspondiente. Muestra el nombre, los puntos de vida y el nombre y daño del **arma en uso** (observa los dos espacios iniciales) y, a continuación, el estado del inventario **reutilizando su método `mostrarEstado()`**:
```
  Thorin | Vida: 100 | Arma: Espada Larga (daño 25)
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
```

---

## Ejercicio 4 – Clase `Combate` (2,5 puntos)

### 4.1. `private static void jugarTurno(Luchador atacante, Luchador enemigo)` (0,75 puntos)

Juega el turno de un luchador:

* Si la vida del atacante es **menor** que la constante `VIDA_PARA_POCION` (30) **y** todavía le queda poción, se la bebe y **no ataca** en este turno.
* Si no, tira **una sola vez** un dado estándar de 6 caras con la clase `Dado` y, según lo que salga:

| Tirada | Qué ocurre |
|--------|------------|
| 1 | El atacante cambia de arma y, después, ataca al enemigo. |
| `Dado.CARAS` (6) | Muestra `¡Golpe crítico de Thorin!` y ataca al enemigo sumando `DANO_CRITICO` al daño del arma (usa la **sobrecarga** de `atacar`). |
| Cualquier otro valor | El atacante ataca al enemigo normalmente. |

> Guarda la tirada en una variable local: si llamas a `tirarDado()` en cada comprobación obtendrás números distintos.

### 4.2. Método `main` (1,75 puntos)

El método `main` está a medio hacer. Los mensajes de cabecera, la lectura de teclado con `Scanner` y las pausas entre turnos ya están programados. Debes completar el código en los puntos marcados con comentarios `// TODO`:

| TODO | Qué hay que hacer | Puntos |
|------|-------------------|--------|
| **TODO 1** | Crear cuatro armas: `espada` ("Espada Larga", 25), `hacha` ("Hacha de Guerra", 35), `baston` ("Bastón de Fuego", 15) y `daga` ("Daga Élfica", 20). | 0,25 |
| **TODO 2** | Crear dos inventarios: `mochilaThorin` (la espada en uso y el hacha) y `mochilaGandalf` (el bastón en uso y la daga). | 0,25 |
| **TODO 3** | Crear los luchadores `thorin` (nombre "Thorin", 100 de vida y su inventario) y `gandalf` (nombre "Gandalf", 100 de vida y su inventario). | 0,25 |
| **TODO 4** | Mostrar el número de luchadores en la arena utilizando el **método de clase** de `Luchador`. | 0,25 |
| **TODO 5** | Escribir la **condición del bucle `while`** (el combate continúa mientras **los dos** luchadores sigan vivos) y, dentro del bucle, incrementar el contador de turno y mostrar la cabecera del turno y el estado de ambos luchadores. | 0,25 |
| **TODO 6** | Dentro del bucle: Thorin juega su turno contra Gandalf y, **solo si Gandalf sigue vivo**, Gandalf juega su turno contra Thorin. Usa `jugarTurno`. | 0,25 |
| **TODO 7** | Al terminar el bucle: mostrar el estado final de ambos luchadores y el nombre del ganador (que puede ser cualquiera de los dos). | 0,25 |

> Para que el proyecto compile desde el principio, en la plantilla las variables de los TODO 1, 2 y 3 están inicializadas a `null`, el TODO 4 muestra un `0` y la condición del `while` es provisional (`turno < 0`). Debes **sustituir** esos valores por el código correcto. Hasta que no completes los TODO 1 a 3, al ejecutar el `main` obtendrás una `NullPointerException`.

---

## Ejemplo de ejecución

Si todo está bien implementado, la ejecución de `Combate.main` producirá una salida con este formato. Como el daño de cada golpe, los cambios de arma, los golpes críticos y la curación de la poción dependen del dado, **los números, el número de turnos e incluso el ganador cambiarán de una ejecución a otra**:

```
==========================================
       BIENVENIDOS A LA ARENA
==========================================
Luchadores en la arena: 2
Thorin vs Gandalf
------------------------------------------
Thorin lleva en su inventario:
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
Gandalf lleva en su inventario:
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: Sí

Pulsa Intro para comenzar el combate...

------------- TURNO 1 -------------
  Thorin | Vida: 100 | Arma: Espada Larga (daño 25)
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
  Gandalf | Vida: 100 | Arma: Bastón de Fuego (daño 15)
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: Sí

¡Golpe crítico de Thorin!
Thorin ataca a Gandalf con Espada Larga (34 + 15 = 49 de daño).
  Gandalf recibe 49 de daño. Vida restante: 51.
Gandalf ataca a Thorin con Bastón de Fuego (28 de daño).
  Thorin recibe 28 de daño. Vida restante: 72.

Pulsa Intro para pasar al siguiente turno...

------------- TURNO 2 -------------
  Thorin | Vida: 72 | Arma: Espada Larga (daño 25)
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
  Gandalf | Vida: 51 | Arma: Bastón de Fuego (daño 15)
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: Sí

Thorin ataca a Gandalf con Espada Larga (26 de daño).
  Gandalf recibe 26 de daño. Vida restante: 25.
Gandalf bebe la poción de vida y recupera 26 puntos de vida (vida: 51).

Pulsa Intro para pasar al siguiente turno...

------------- TURNO 3 -------------
  Thorin | Vida: 72 | Arma: Espada Larga (daño 25)
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
  Gandalf | Vida: 51 | Arma: Bastón de Fuego (daño 15)
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: No

Thorin ataca a Gandalf con Espada Larga (30 de daño).
  Gandalf recibe 30 de daño. Vida restante: 21.
Gandalf ataca a Thorin con Bastón de Fuego (23 de daño).
  Thorin recibe 23 de daño. Vida restante: 49.

Pulsa Intro para pasar al siguiente turno...

------------- TURNO 4 -------------
  Thorin | Vida: 49 | Arma: Espada Larga (daño 25)
    Inventario: *Espada Larga (25) / Hacha de Guerra (35) | Poción de vida: Sí
  Gandalf | Vida: 21 | Arma: Bastón de Fuego (daño 15)
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: No

Thorin cambia de arma y empuña Hacha de Guerra (daño 35).
Thorin ataca a Gandalf con Hacha de Guerra (49 de daño).
  Gandalf recibe 49 de daño. Vida restante: 0.

==========================================
Estado final tras 4 turnos:
  Thorin | Vida: 49 | Arma: Hacha de Guerra (daño 35)
    Inventario: Espada Larga (25) / *Hacha de Guerra (35) | Poción de vida: Sí
  Gandalf | Vida: 0 | Arma: Bastón de Fuego (daño 15)
    Inventario: *Bastón de Fuego (15) / Daga Élfica (20) | Poción de vida: No
¡Thorin es el ganador de La Arena!
==========================================
```

---

## Resumen de la puntuación

| Ejercicio | Contenido | Puntos |
|-----------|-----------|--------|
| 1 | `Arma`: constructores y `calcularDano` con `Dado` | 1,5 |
| 2 | `Inventario`: constructores, `cambiarArma`, `usarPocion`, `setArma1`/`setArma2` | 2,5 |
| 3 | `Luchador`: constructores, `recibirDano`, `estaVivo`, `atacar` (x2), `cambiarArma`, `tomarPocion`, `mostrarEstado` | 3,5 |
| 4 | `Combate`: `jugarTurno` y los `TODO` del `main` | 2,5 |
| | **TOTAL** | **10** |

### Criterios de corrección

* Uso correcto de `this` (para distinguir atributos de parámetros y para encadenar constructores con `this(...)`).
* Uso de las constantes (`static final`) en lugar de valores literales.
* Uso correcto de los métodos `static` de `Dado` (invocados a través del nombre de la clase).
* Reutilización de métodos existentes (setters con validación, `armaValida`, `esDanoValido`, `mostrarEstado` del inventario, la sobrecarga de `atacar`…).
* Uso correcto de la anotación `@Override` en el método de la interfaz.
* Respeto de la encapsulación: no acceder directamente a atributos privados de otras clases.
* Correcta gestión de las referencias: `armaEnUso` siempre apunta a `arma1` o a `arma2`.
* Los mensajes por pantalla coinciden con el formato pedido.
* Código limpio, bien indentado y legible.

**¡Mucha suerte en La Arena!**
