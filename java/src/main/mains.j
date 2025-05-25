(manu)EN VEZ DE USAR EL BOOLEAN EN GAME HACER:
    public void quitWeapons()
            currentPlayer.quitWeapon();
            currentPlayer.setWeapon(true); // en vez de simplemente poner: variable = true;
y en gameState de Game:
    currentPlayer.getErase() al final

VER GUIA.txt

nextSTEP V2
NO OLVIDAR: 
    ->CTE!
    ->@@ ruby!
******************************************************************************************************
NEXTSTEP, mover un jugador:
    direction = actualDirection(preferredDirection); ACTUA COMO FILTRO USANDO MOVE(ver este)
    labyrinth.putPlayer(direction, currentPlayer);
******************************************************************************************************
MOVER UN MONSTER:
    public void moveMonsterTo(Monster monster) // random
        int[] pos = randomEmptyPos();
        int newRow = pos[ROW]; int newCol = pos[COL];
        int oldRow = monster.getRow(); int oldCol = monster.getCol();
        updateOldPos(oldRow, oldCol); monsters[oldRow][oldCol] = null;
        addMonster(newRow, newCol, monster);
    public void moveMonsterTo(Monster monster) // NO random
            int oldRow = monster.getRow();
            int oldCol = monster.getCol();
            ArrayList<Directions> moves = validMoves2(oldRow, oldCol);
            int randomIndex = Dice.randomPos(moves.size());
            Directions newDir = moves.get(randomIndex);
            int [] newPos = dir2Pos(oldRow, oldCol, newDir);
            int newRow = newPos[ROW];
            int newCol = newPos[COL];
            updateOldPos(oldRow, oldCol);
            monsters[oldRow][oldCol] = null;
            addMonster(newRow, newCol, monster);
******************************************************************************************************
PARA ACTUALIZAR POS:
    updateOldPos(oldRow, oldCol);
    players[oldRow][oldCol] = null;
******************************************************************************************************
PARA ACTUALIZAR FUZZYPLAYERS:
            currentPlayer = new FuzzyPlayer(currentPlayer);
            players.set(currentPlayerIndex, currentPlayer);
            labyrinth.updatePlayers(currentPlayer);
******************************************************************************************************
PARA -transformar- PLAYER EN MONSTER:
    LAB:
        public void updatePlayers2(Player player, int row, int col) 
                if (player == null) 
                    players[row][col] = null;
                    updateOldPos(row, col);   
                else 
                    players[player.getRow()][player.getCol()] = player;
        public void updatePlayers2(Monster monster, int row, int col) 
            if (monster == null) 
                monsters[row][col] = null;
                updateOldPos(row, col);   
            else 
                monsters[monster.getRow()][monster.getCol()] = monster;
    MONSTER:
        public Monster(Player player) 
            super(String.valueOf(player.getNumber()), player.getIntelligence(), player.getStrength(), player.getHealth());
        public Player(char number, Monster monster) 
            this(number, monster.getIntelligence(), monster.getStrength());
    GAME:
        public void transformPlayerToMonster(int playerIndex) 
            if (playerIndex >= 0 && playerIndex < players.size()) 
                Player player = players.get(playerIndex);
                Monster monster = new Monster(player);
                players.remove(playerIndex);  
                monsters.add(monster);      
                labyrinth.updatePlayers2(null, player.getRow(), player.getCol());  
                labyrinth.addMonster(player.getRow(), player.getCol(), monster);  
        public void transformMonsterToPlayer(int monsterIndex) 
            if (monsterIndex >= 0 && monsterIndex < monsters.size()) 
                Monster monster = monsters.get(monsterIndex);
                int row = monster.getRow();
                int col = monster.getCol();
                int tam = players.size();
                Player player = new Player((char) (tam + '0'), monster);
                monsters.remove(monsterIndex);  // Eliminar el monstruo de la lista
                players.add(player);            // Agregar el nuevo jugador a la lista
                labyrinth.updatePlayers2(null, monster.getRow(), monster.getCol()); // Actualizar el jugador en el laberinto
                labyrinth.putPlayer2D(-1, -1, row, col, player);
******************************************************************************************************
EXAMEN OTRO GRUPO:
    ArrayList<CombatElement> elementosCombate = new ArrayList<>();
            elementosCombate.add(new Weapon(Dice.weaponPower(), Dice.usesLeft()));
            elementosCombate.add(new Shield(Dice.shieldPower(), Dice.usesLeft()));
            elementosCombate.add(new FaultyWeapon(Dice.weaponPower(), Dice.usesLeft()));
    System.out.println(((Weapon)elementosCombate.get(elementosCombate.size()-1)).attack());

EXAMEN MI GRUPO:
    lab = Irrgarten::Labyrinth.new(6, 6, 0, 3)
    player = Irrgarten::Player.new(0, Irrgarten::Dice.random_intelligence, Irrgarten::Dice.random_strength)  
    lab.putPlayer2D(-1, -1, 2, 2, player)
    puts lab.to_string
******************************************************************************************************
REWARDS:
    Game::manageReward(winner); 
    en nextStep de Game que usa managerReward y este
    usa receiveReward de Player para recibir el arma
******************************************************************************************************
ELIMINAR ARMA:
    public void quitWeapons() 
        if (!active) {
            for (int i = 0; i < players.size(); i++) 
                Player p = players.get(i); // en vez de recorrer todos, puede ser solo el current!
                p.quitWeapon();
        active = true;
    public boolean gotWeapons() 
        boolean weapon = false;
        for (int i = 0; i < players.size(); i++) 
            Player p = players.get(i); // en vez de recorrer todos, puede ser solo el current!
            if (p.gotWeapon()){
                weapon = true;
                break;
        return weapon;
    public void play() 
            boolean endOfGame = false;
            boolean conversion;
            while (!endOfGame) 
                view.showGame(game.getGameState());
                if (!game.getGameState().getActive() && game.gotWeapons()) 
                    conversion = view.getActive();
                    if (conversion) 
                        game.quitWeapons();
                        view.showGame(game.getGameState());
                Directions direction = view.nextMove();
                endOfGame = game.nextStep(direction);
******************************************************************************************************
ruby::ruby
    Directions::DOWN 
    Irrgarten::Directions::UP
    Irrgarten::Dice.random_intelligence 
    Irrgarten::FuzzyPlayer.new(player)
    controller = Control::Controller.new(game, text_ui)

MOVER UN JUGADOR (OPCIONES):
    putPlayer(Directions direction, Player player)                                         // mueve el jugador A/A/I/D
    dir2Pos                                                                                // dada una fila, col y direccion (A/A/I/D) me devuelve la nueva fila y col
    private Monster putPlayer2D(int oldRow, int oldCol, int row, int col, Player player)   // mueve el jugador a una coordenada

******************************************************************************************************

CONSTRUCTORES y copiaaaaaaaaaaaaaaaaaaaaaaa
Point (int x, int y, int z)
    ...
Point (int x, int y)
    this (x, y, 0)

def initialize (x, y, z)
    ...
def self.new_2D(x, y)
    new(x, y, 0)

SETTER RUBY CLASE
def self.MAYORIA_EDAD=e 
    @@MAYORIA_EDAD=e

RANDOM
    private static Random generator = new Random()
    generator.nextInt() + 1 -> me devuelve un numero positivo != de 0
    generator.nextInt(m) + n -> me devuelve un numero entre n y m
    @@generator = Random.new
    @@generator.rand < 0.3 true

ABSTRACT
    1.
    2.
    public abstract class LabyrinthCharacter
        public abstract float attack;
    public class Player extends LabyrinthCharacter
        @Override
        public float attack;
    public **abstract** class Monster extends LabyrinthCharacter
        public abstract float attack;
    public class FireMonster extends Monster
        @Override
        public float attack;

ARRAYLIST
    JAVA
        private ArrayList<Shield> shields; 
            // INICIALIZACION
            shields = new ArrayList<>();
    RUBY
            // INICIALIZACION
            @shields = Array.new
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

RUBY PRIVATE
    private : metodoInstanciaPrivado
    private_class_method : metodoClasePrivado

******************************************************************************************************
// METODOS ARRAYLIST (NO []!!!!)
ArrayList<Directions> validMoves
    boolean contained = validMoves.contains(direction)
    @contained = validMoves.include?(direction)
    validMoves.get(0)
    @validMoves[0]
ArrayList<Directions> output = new ArrayList<>()
    output.add(Directions.DOWN)
    @output << (Directions::DOWN)
    output.remove(dir)
    @weapons.delete(wi)
***********************************************************
                        -.to_s-
// DEVOLVER ARRAYS[] (JAVA/RUBY)
private int[] dir2Pos(...) {
    return new int[] {row, col} <=> return [row, col]
}
// DEVOLVER OBJ (JAVA/RUBY)
return new Shield(Dice.shieldPower(), Dice.usesLeft());
Weapon.new(Dice.weapon_power, Dice.uses_left)
******************************************************************************************************

WEAPON / SHIELD                                        MONSTER
    -POWER / PROTECTION                                 -DEAD
    -USES                                               -ATTACK
    -ATTACK / PROTECT return power/protection           -SETPOS/GETPOS
    -DISCARD_ELEMENT => uses                            -GOTWOUNDED => --HEALTH
DICE                                                    -DEFEND
    -RANDOMPOS                                         PLAYER (VER HITS)
    -WHOSTARTS                                              -RESURRECT
    -RANDOM_INTELLIGENCE/STRENGTH                           -SET/GETPOS
    -RESURRECT                                              -GET_NUMBER
    -REWARDS                                                -DEAD
    -POWER                                                  -MOVE
    -USES_LEFT => ARMAS                                     -ATTACK
    -INTENSITY => ATAQUES                                   -DEFEND
LABYRINTH                                                   -RECEIVE_SHIELDS/WEAPON/REWARD
    -SPREAD_PLAYERS                                         -NEW_WEAPON/SHIELD
    -HAVE_WINNER                                            -SUM_WEAPON/SHIELD                                                 
    -ADD_MONSTER                                            -MANAGE_HIT => Indica si el personaje perdió después del golpe
    -PUT_PLAYER                                             -RESET_HITS
    -PUT_PLAYER2D                                           -GOTWOUNDED
    -ADD_BLOCK                                              -INCONQUESTED => ++HITS
    -VALID_MOVES                                            -DEFENSIVE_ENERGY
    -POS_OK                                             GAMESTATE
    -EMPTY/MONSTER/EXIT_POS                                 -***-
    -CAN_STEP_ON                                        
    -UPDATE_OLD_POS                                             
    -DIR2POS                                               
    -RANDOM_EMPTY_POS                                  
    -PUT_PLAYER_2D                                         
GAME                                                        
    -FINISHED
    -NEXT_STEP
    -GET_GAME_STATE
    -CONFIGURE_LABYRINTH
    -NEXT_PLAYER
    -ACTUAL_DIRECTION, filtro
    -COMBAT
    -MANAGE_REWARD/RESURRECTION
    -LOG'S
