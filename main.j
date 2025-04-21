NO OLVIDAR: 
    ->CTE! -> EN RUBY
    ->@@ -> ruby!
    -CrazyPlayer < Irrgarten::Player

**********borrar comentarios del que hay en turing***************
    
MONSTER 
    -defend y attack aleatorios

PLAYER 
    -MOVE -> si me quiero mover a UP y UP es valida dentro de mis opciones
    -attack y defend con sums
    -receiveWeapon/Shield -> descartar las armas que ya no sirven y añadir otra

LABYRINTH
    -

GAME
    -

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
