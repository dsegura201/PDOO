NO OLVIDAR: 
    ->CTE! -> EN RUBY
    ->@@ -> ruby!
    -CrazyPlayer < Irrgarten::Player

- PROTECTED java:
    - son públicos dentro del mismo paquete
    - son accesibles desde subclases de otros paquetes 
    - pero no vale a.metodoProtegido!!
- PROTECTED ruby: 
    - todo vale mientras estés dentro de la clase o subclases

- Pato extends Animal implements a, b 

- abstract class Estudiante 
- class EstudianteUniversitario extends Estudiante
- class Curso<T extends Estudiante> con public Curso(T estudiante)
- Curso<EstudianteUniversitario> curso = new Curso<>(e);

- class Persona: andar, hablar
- class Profesor < Persona: hablar, explicar
- Persona p = new Profesor()
- ((Profesor)p).explicar(); // en realidad p es una persona

// cambiar todo lo de abajo!!
    
MONSTER 
    -defend y attack aleatorios

PLAYER 
    -MOVE -> si me quiero mover a UP y UP es valida dentro de mis opciones
    -attack y defend con sums
    -receiveWeapon/Shield -> descartar las armas que ya no sirven y añadir otra

LABYRINTH
    -canStepOn -> si es transitable(i,j)
    -validMoves -> desde mi pos, me da las posibles casillas a las que me puedo mover 
    -dir2pos -> dada (i,j) y una direccion me devuelve (i*, j*), solo  me muevo 1 casilla
    -randomEmptyPos
    -updateOldPos -> El método es llamado cuando un jugador abandona una casilla y se
                     encarga de dejar la casilla que se abandona en el estado correcto.

    -putPlayer2D -> mueve un jugador desde una (i, j) a otra y DETECTA si hay monster
    -putPlayer -> solo se mueve una posicion (DIRECTION) // devuevo monster tmb
    -spreadPlayers
    *******************************************
                -labyrinth.addMonster(3, 1, m1);
                -monsters.add(m1);
                y
                -putPlayer2d
    ******************************************* 
GAME
    // Actualizar los *2 atributos que indican el jugador actual
    // importante!: siempre que actualicemos el index,
    // hay que actualiz current
    currentPlayer = players.get(currentPlayerIndex);    
    **** labyrinth.addMonster y @monsteres << m
        ----------------------------------------------------------------------
        -actualDirection -> dada una direccion (teclado), maneja el juego
        -nextStep -> dada una direccion (teclado), maneja el juego (TODO)

TEXTUI


CONTROLLER

DICE
    -randomPos 
    -whoStarts
    -random-Intelligence/strength
    -resurrectPlayer
    -weapons/health/shield-Reward
    -weapon/shield-Power
    -usesLeft
    -intensity
    -discardElement

GAMESTATE
    -labyrinth, players, monsters, current, winner, log

WEAPON(power, uses)
    -attack -> return power 

SHIELD(protection, uses)
    -deffend -> return protection
----------------------------------------------
(En ambos tenemos discard, para descartarlo)

----------------------------------------------------------------------
ATRIBUTOS INST. CLASE 
    -VISIBILIDAD: CLASE (NO INST.)
    -def self.mi_atributo=(valor) @@mi_atributo = valor end

ARRAYLIST
    JAVA
        private ArrayList<Shield> shields; 
            // INICIALIZACION
            shields = new ArrayList<>();
    RUBY
        // INICIALIZACION
        @shields = Array.new
        @shields = []
        @labyrinth = Array.new(@n, @@EMPTY_CHAR)
        @labyrinth = Array.new(@nRows) {
                    Array.new(@nCols, @@EMPTY_CHAR)
        }
VECTORES
    JAVA
        private char[][] labyrinth;
            // INICIALIZACION (for)
        private int[] p;
            // INICIALIZACION
            p = new int[size];
            int[] p = new int[size]; // OK

    RUBY
        // INICIALIZACION
        @labyrinth = Array.new(@nRows) {
                Array.new(@nCols, @@EMPTY_CHAR)
        }

METODOS ARRAYLIST JAVA: boolean add(E e), void add(int index, E element), E get(int index), E set(int index, E element), E remove(int index), boolean remove(Object o), void clear(), boolean contains(Object o), int size(),  
METODOS ARRAY RUBY: push(e) o << e, insert(index, element), arr[index], delete(obj), clear, include?(obj), size

FOR (RUBY)
    -5.times do (|i|) -> empieza en 0
    -(0...nplayers).each do |i| (i = 0; i < nplayers)

RAND (RUBY)
    -numero = rand(a..b) -> incluye ambos 
    -rand(a..@@MAX_STRENGTH) -> me olvido del +1
    -rand(a...b) -> excluye a b

RUBY PRIVATE
    private : metodoInstanciaPrivado
    private_class_method : metodoClasePrivado

DEVOLVER ARRAYS/OBJ
    return new int[] {row, col} <=> return [row, col]
    return new Shield(Dice.shieldPower(), Dice.usesLeft());
----------------------------------------------------------------------
