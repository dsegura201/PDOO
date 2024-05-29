/**
 * @file Labyrinth.java
 * @brief Clase que representa el laberinto.
 */

package irrgarten;

import java.util.ArrayList;
 
/**
 * @brief Clase que representa un laberinto con jugadores y monstruos.
 */
public class Labyrinth {
    private static final char BLOCK_CHAR = 'X'; /// < Carácter para representar un bloque. 
    private static final char EMPTY_CHAR = '-'; /// < Carácter para representar una casilla vacía. 
    private static final char MONSTER_CHAR = 'M'; /// < Carácter para representar un monstruo. 
    private static final char COMBAT_CHAR = 'C'; /// < Carácter para representar una casilla de combate. 
    private static final char EXIT_CHAR = 'E'; /// < Carácter para representar la salida del laberinto. 
    private static final int ROW = 0; /// < Índice para la fila en la matriz. 
    private static final int COL = 1; /// < Índice para la columna en la matriz. 
    private int nRows; /// < Número de filas del laberinto. 
    private int nCols; /// < Número de columnas del laberinto. 
    private int exitRow; /// < Fila de la salida del laberinto.
    private int exitCol; /// < Columna de la salida del laberinto. 
    private Monster[][] monsters; /// < Matriz para almacenar monstruos en el laberinto. 
    private Player[][] players; /// < Matriz para almacenar jugadores en el laberinto. 
    private char[][] labyrinth; /// < Matriz que representa el laberinto. 

    /**
     * @brief Constructor de la clase Labyrinth.
     * @param nRows Número de filas del laberinto.
     * @param nCols Número de columnas del laberinto.
     * @param exitRow Fila de la salida del laberinto.
     * @param exitCol Columna de la salida del laberinto.
     */
    public Labyrinth(int nRows, int nCols, int exitRow, int exitCol) {
        this.nRows = nRows;
        this.nCols = nCols;
        this.exitCol = exitCol;
        this.exitRow = exitRow;
        labyrinth = new char[nRows][nCols];
        monsters = new Monster[nRows][nCols];
        players = new Player[nRows][nCols];
        for (int i = 0; i < nRows; i++)
            for (int j = 0; j < nCols; j++)
                labyrinth[i][j] = EMPTY_CHAR;
        labyrinth[exitRow][exitCol] = EXIT_CHAR;
    }

    /**
     * @brief Método para esparcir jugadores en el laberinto.
     * @param players Lista de jugadores a esparcir.
     */
    public void spreadPlayers(ArrayList<Player> players){
        for (int i=0; i<players.size(); i++){
            Player p = players.get(i);
            int[] pos = randomEmptyPos();
            putPlayer2D(-1, -1, pos[ROW], pos[COL], p);
        }
    }   

    /**
     * @brief Verifica si hay un ganador en el laberinto.
     * @return true si hay un ganador, false en caso contrario.
     */
    public boolean haveAWinner() {
        if (players[exitRow][exitCol] != null)
            return true;
        return false;
    }
 
    /**
     * @brief Representación del laberinto en forma de cadena.
     * @return Cadena que representa el laberinto.
     */
    public String toString() {
        String str = "";
        for (int i = 0; i < nRows; i++) {
            for (int j = 0; j < nCols; j++) {
                str += labyrinth[i][j];
                str += " ";
            }
            str += "\n";
        }
        return str;
    }

    /**
     * @brief Método para agregar un monstruo en una posición específica.
     * @param row Fila donde agregar el monstruo.
     * @param col Columna donde agregar el monstruo.
     * @param monster El monstruo a agregar.
     */
    public void addMonster(int row, int col, Monster monster) {
        if (posOK(row, col)) 
            if (labyrinth[row][col] == EMPTY_CHAR) {
                labyrinth[row][col] = MONSTER_CHAR;
                monsters[row][col] = monster;
                monster.setPos(row, col);
            }
    }

    /**
     * @brief Método para colocar un jugador en el laberinto en una dirección específica.
     * @param direction Dirección en la que colocar al jugador.
     * @param player El jugador a colocar.
     * @return El monstruo que estaba en la posición si había uno.
     */
    public Monster putPlayer(Directions direction, Player player) {
        int oldRow = player.getRow();
        int oldCol = player.getCol();
        int [] newPos = dir2Pos(oldRow, oldCol, direction);
        Monster monster = putPlayer2D(oldRow, oldCol, newPos[ROW], newPos[COL], player);
        return monster;
    }

    /**
     * @brief Método para agregar un bloque en el laberinto.
     * @param orientation Orientación del bloque.
     * @param startRow Fila de inicio del bloque.
     * @param startCol Columna de inicio del bloque.
     * @param length Longitud del bloque.
     */
    public void addBlock(Orientation orientation, int startRow, int startCol, int length) {
        int incRow, incCol;
        if (orientation == Orientation.VERTICAL) {
            incRow = 1;
            incCol = 0;
        }
        else {
            incRow = 0;
            incCol = 1;
        }
        int row = startRow;
        int col = startCol;
        while (posOK(row, col) && emptyPos(row, col) && length > 0) {
            labyrinth[row][col] = BLOCK_CHAR;
            length -= 1;
            row += incRow;
            col += incCol;
        }
    }

    /**
     * @brief Obtiene las direcciones válidas desde una posición dada en el laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return Arreglo de direcciones válidas desde la posición dada.
     */
    public ArrayList<Directions> validMoves(int row, int col) {
        ArrayList<Directions> output = new ArrayList<>();
        if (canStepOn(row+1, col))
            output.add(Directions.DOWN);
        if (canStepOn(row-1, col))
            output.add(Directions.UP);
        if (canStepOn(row, col+1))
            output.add(Directions.RIGHT);
        if (canStepOn(row, col-1))
            output.add(Directions.LEFT);
        return output;
    }
    
    /**
     * @brief Verifica si una posición dada está dentro de los 
     * límites del laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si la posición está dentro de los límites, 
     * false en caso contrario.
     */
    private boolean posOK(int row, int col) {
        return (row >= 0 && row < nRows) && (col >= 0 && col < nCols);
    }

    /**
     * @brief Verifica si una posición dada está vacía en el laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si la posición está vacía, false en caso contrario.
     */
    private boolean emptyPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EMPTY_CHAR;
    }

    /**
     * @brief Verifica si una posición dada contiene 
     * un monstruo en el laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si la posición contiene un monstruo, 
     * false en caso contrario.
     */
    private boolean monsterPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == MONSTER_CHAR;
        // o bien // monsters[row][col] != null
    }
    
    /**
     * @brief Verifica si una posición dada es la salida 
     * del laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si la posición es la salida, 
     * false en caso contrario.
     */
    private boolean exitPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EXIT_CHAR;
    }
 
    /**
     * @brief Verifica si una posición dada es una casilla 
     * de combate en el laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si la posición es una casilla de combate, 
     * false en caso contrario.
     */
    private boolean combatPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == COMBAT_CHAR;
    }

    /**
     * @brief Verifica si es posible pisar una posición 
     * dada en el laberinto.
     * @param row Fila de la posición.
     * @param col Columna de la posición.
     * @return true si es posible pisar la posición, 
     * false en caso contrario.
     */
    private boolean canStepOn(int row, int col) {
        return posOK(row, col) && emptyPos(row, col) 
        || monsterPos(row, col) || exitPos(row, col);
    }

    /**
     * @brief Actualiza la posición anterior de un jugador o monstruo.
     * @param row Fila de la posición anterior.
     * @param col Columna de la posición anterior.
     */
    private void updateOldPos(int row, int col) {
        if (posOK(row, col)) {
            if (combatPos(row, col))
                labyrinth[row][col] = MONSTER_CHAR;
            else
                labyrinth[row][col] = EMPTY_CHAR;
        }
    }

    /**
     * @brief Calcula la nueva posición en función de la dirección dada.
     * @param row Fila de la posición actual.
     * @param col Columna de la posición actual.
     * @param direction Dirección en la que moverse.
     * @return Arreglo de dos elementos con la nueva fila y columna.
     */
    private int[] dir2Pos(int row, int col, Directions direction) {
        switch (direction) {
            case UP:
                row -= 1;
                break;
            case DOWN:
                row += 1;
                break;        
            case RIGHT:
                col += 1;
                break;
            case LEFT:
                col -= 1;
                break;
            default:
                break;
        }
        return new int[] {row, col};
    }
    
    /**
     * @brief Encuentra una posición vacía aleatoria en el laberinto.
     * @return Arreglo de dos elementos con la fila 
     * y columna de la posición vacía.
     */
    private int[] randomEmptyPos() {
        int row;
        int col;
        do {
            row = Dice.randomPos(nRows);
            col = Dice.randomPos(nCols);
        } while (!emptyPos(row, col));
        return new int[] {row, col};
    }

    /**
     * @brief Coloca un jugador en el laberinto en una posición específica.
     * @param oldRow Fila de la posición anterior del jugador.
     * @param oldCol Columna de la posición anterior del jugador.
     * @param row Fila de la nueva posición del jugador.
     * @param col Columna de la nueva posición del jugador.
     * @param player El jugador a colocar.
     * @return El monstruo que estaba en la posición si había uno.
     */
    private Monster putPlayer2D(int oldRow, int oldCol, int row, int col, Player player){
        Monster output = null;
        if (canStepOn(row, col)){
            if (posOK(oldRow, oldCol)){
                Player p = players[oldRow][oldCol];
                if (p == player){
                    updateOldPos(oldRow, oldCol);
                    players[oldRow][oldCol] = null;
                }
            }
            boolean monsterPos = monsterPos(row, col);
            if (monsterPos){
                labyrinth[row][col] = COMBAT_CHAR;
                output = monsters[row][col];
            }
            else{
                char number = player.getNumber();
                labyrinth[row][col] = number;
            }
            players[row][col] = player;
            player.setPos(row, col);
        }
        return output;
    }
    
    public void earthquake(Player p) {  
        int playerRow = p.getRow();
        int playerCol = p.getCol();
        ArrayList<Directions> moves = validMoves2(playerRow, playerCol);
        int tam = moves.size();
        int i = Dice.randomTeleport(tam);
        int[] pos = dir2Pos(p.getRow(), p.getCol(), moves.get(i));
        putPlayer2D(p.getRow(), p.getCol(), pos[0], pos[1], p);
    }
    
    public ArrayList<Directions> validMoves2(int row, int col) {
        ArrayList<Directions> output = new ArrayList<>();
        if (canStepOn(row+1, col) && !exitPos(row+1, col))
            output.add(Directions.DOWN);
        if (canStepOn(row-1, col) && !exitPos(row-1, col))
            output.add(Directions.UP);
        if (canStepOn(row, col+1) && !exitPos(row, col+1))
            output.add(Directions.RIGHT);
        if (canStepOn(row, col-1) && !exitPos(row, col-1))
            output.add(Directions.LEFT);
        return output;
    }

    /**
     * @brief Actualiza la posición de un jugador en la matriz de jugadores.
     * @param oldPlayer El jugador con la posición anterior.
     */
    public void updatePlayers(Player oldPlayer) {
        players[oldPlayer.getRow()][oldPlayer.getCol()] = oldPlayer;
    }
}