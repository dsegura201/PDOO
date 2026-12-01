# PDOO – Irrgarten

Juego de rol por turnos en un laberinto, desarrollado en **Java** y **Ruby** para la asignatura *Programación y Diseño Orientado a Objetos* (PDOO).

Los jugadores recorren un laberinto lleno de monstruos, combaten con armas y escudos, y gana quien llega a la salida. El nombre viene del alemán *Irrgarten* (laberinto).

## Cómo funciona

- **Laberinto**: cuadrícula con bloques (muros), monstruos y una salida. Los jugadores se reparten por casillas aleatorias.
- **Turnos**: cada jugador elige una dirección. Si la casilla tiene un monstruo, se inicia un combate de hasta 10 rondas.
- **Combate**: jugador y monstruo se turnan los ataques. Si el jugador gana, recibe una recompensa de armas, escudos y salud.
- **Jugador muerto**: pierde el turno, pero cada ronda tiene una probabilidad de resucitar. Al resucitar se convierte en un `FuzzyPlayer`, con movimientos y combate menos predecibles.
- **Azar**: la clase `Dice` centraliza todos los valores aleatorios (inteligencia, fuerza, recompensas, quién empieza, etc.).

## Estructura

```
irrgarten/
├── java/
│   └── src/
│       ├── irrgarten/        Lógica del juego (Game, Labyrinth, Player, FuzzyPlayer,
│       │                     Monster, Weapon, Shield, Dice, CardDeck...)
│       │   ├── UI/           Interfaz de texto y gráfica (Swing)
│       │   └── controller/   Controlador (patrón MVC)
│       └── main/             Punto de entrada (mainJava)
└── ruby/
    └── src/
        ├── Irrgarten/        Misma lógica del juego en Ruby
        └── Main/             Punto de entrada (MainRuby)
```

## Conceptos de POO que se practican

- Herencia (`LabyrinthCharacter` → `Player` / `Monster`, y `Player` → `FuzzyPlayer`)
- Polimorfismo (`attack()`, `defend()`, `move()` sobrescritos en `FuzzyPlayer`)
- Patrón MVC (`Game`, `UI`, `Controller`)
- Encapsulación y documentación con Doxygen
- La misma arquitectura implementada en dos lenguajes (Java y Ruby)

## Cómo ejecutarlo

**Java** (versión con interfaz gráfica, 2 jugadores): abre `irrgarten/java` como proyecto en NetBeans y ejecuta `main.mainJava`, o compila `src/` con `javac` y lanza `main.mainJava`.

**Ruby** (versión de texto):

```bash
cd irrgarten/ruby/src/Main
ruby MainRuby.rb
```
