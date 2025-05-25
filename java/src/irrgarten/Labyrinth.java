/**
 * @file Labyrinth.java
 * 
 * @brief Clase que representa el laberinto donde se desarrolla el juego Irrgarten.
 */

package irrgarten;

import java.util.ArrayList;

/**
 * @class Labyrinth
 * @brief Representa el entorno del juego con celdas que pueden contener
 *        jugadores, monstruos, bloques o la salida.
 */
public class Labyrinth {

    private static final char BLOCK_CHAR = 'X'; /**< Representación de una celda bloqueada */
    private static final char EMPTY_CHAR = '-'; /**< Representación de una celda vacía */
    private static final char MONSTER_CHAR = 'M'; /**< Representación de una celda con monstruo */
    private static final char COMBAT_CHAR = 'C'; /**< Representación de una celda con combate activo */
    private static final char EXIT_CHAR = 'E'; /**< Representación de la salida del laberinto */
 
    private static final int ROW = 0; /**< Índice de fila en una posición */
    private static final int COL = 1; /**< Índice de columna en una posición */
 
    private int nRows; /**< Número de filas del laberinto */
    private int nCols; /**< Número de columnas del laberinto */
    private int exitRow; /**< Fila donde se encuentra la salida */
    private int exitCol; /**< Columna donde se encuentra la salida */

    private Player[][] players; /**< Matriz que contiene jugadores por celda */
    private Monster[][] monsters; /**< Matriz que contiene monstruos por celda */
    private char[][] labyrinth; /**< Matriz de caracteres que representa visualmente el laberinto */

    /**
     * @brief Constructor del laberinto.
     * @param nRows   Número de filas.
     * @param nCols   Número de columnas.
     * @param exitRow Fila donde está la salida.
     * @param exitCol Columna donde está la salida.
     */
    public Labyrinth(int nRows, int nCols, int exitRow, int exitCol) {
        this.nRows = nRows;
        this.nCols = nCols;
        this.exitRow = exitRow;
        this.exitCol = exitCol;
        players = new Player[nRows][nCols];
        monsters = new Monster[nRows][nCols];
        labyrinth = new char[nRows][nCols];
        for (int i = 0; i < nRows; i++) {
            for (int j = 0; j < nCols; j++) {
                labyrinth[i][j] = EMPTY_CHAR;
            }
        }
        labyrinth[exitRow][exitCol] = EXIT_CHAR;
    }

    /**
     * @brief Verifica si hay un ganador.
     * @return Verdadero si algún jugador está en la salida.
     */
    public boolean haveAWinner() {
        return players[exitRow][exitCol] != null;
    }

    /**
     * @brief Distribuye aleatoriamente los jugadores en posiciones vacías.
     * @param players Lista de jugadores a distribuir.
     */
    public void spreadPlayers(ArrayList<Player> players) {
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            int[] pos = randomEmptyPos();
            putPlayer2D(-1, -1, pos[ROW], pos[COL], p);
        }
    }

    /**
     * @brief Inserta un jugador en una nueva posición dentro del laberinto.
     * @param oldRow Fila anterior.
     * @param oldCol Columna anterior.
     * @param row Fila destino.
     * @param col Columna destino.
     * @param player Jugador a mover.
     * @return Monstruo encontrado en la celda destino (si existe).
     */
    private Monster putPlayer2D(int oldRow, int oldCol, int row, int col, Player player) {
        Monster output = null;
        if (canStepOn(row, col)) {
            if (posOK(oldRow, oldCol)) {
                Player p = players[oldRow][oldCol];
                if (p == player) {
                    updateOldPos(oldRow, oldCol);
                    players[oldRow][oldCol] = null;
                }
            }
            boolean monsterPos = monsterPos(row, col);
            if (monsterPos) {
                labyrinth[row][col] = COMBAT_CHAR;
                output = monsters[row][col];
            } else {
                char number = player.getNumber();
                labyrinth[row][col] = number;
            }
            players[row][col] = player;
            player.setPos(row, col);
        }
        return output;
    }

    /**
     * @brief Agrega un monstruo a una celda vacía.
     * @param row Fila destino.
     * @param col Columna destino.
     * @param monster Monstruo a agregar.
     */
    public void addMonster(int row, int col, Monster monster) {
        if (posOK(row, col) && emptyPos(row, col)) {
            labyrinth[row][col] = MONSTER_CHAR;
            monsters[row][col] = monster;
            monster.setPos(row, col); // importante
        }
    }

     /**
     * @brief Devuelve las direcciones válidas en las que un jugador puede moverse desde cierta posición.
     * @param row Fila actual.
     * @param col Columna actual.
     * @return Lista de direcciones válidas.
     */
    public ArrayList<Directions> validMoves(int row, int col) {
        ArrayList<Directions> output = new ArrayList<>();
        if (canStepOn(row + 1, col)) {
            output.add(Directions.DOWN);
        }
        if (canStepOn(row - 1, col)) {
            output.add(Directions.UP);
        }
        if (canStepOn(row, col + 1)) {
            output.add(Directions.RIGHT);
        }
        if (canStepOn(row, col - 1)) {
            output.add(Directions.LEFT);
        }
        return output;
    }

    /**
     * @brief Verifica si una posición está dentro de los límites del laberinto.
     * @param row Fila a verificar.
     * @param col Columna a verificar.
     * @return Verdadero si la posición es válida.
     */
    private boolean posOK(int row, int col) {
        return (row >= 0 && row < nRows) && (col >= 0 && col < nCols);
    }

    /**
     * @brief Verifica si una celda está vacía.
     * @param row Fila.
     * @param col Columna.
     * @return Verdadero si la celda está vacía.
     */
    private boolean emptyPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EMPTY_CHAR;
    }

     /**
     * @brief Verifica si hay un monstruo en la posición indicada.
     * @param row Fila.
     * @param col Columna.
     * @return Verdadero si hay un monstruo.
     */
    public boolean monsterPos(int row, int col) {
        // o monsters[row][col] != null (verlo en el resuelto)
        return posOK(row, col) && labyrinth[row][col] == MONSTER_CHAR;
    }

     /**
     * @brief Verifica si la celda corresponde a la salida.
     * @param row Fila.
     * @param col Columna.
     * @return Verdadero si es la salida.
     */
    public boolean exitPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EXIT_CHAR;
    }

    /**
     * @brief Verifica si hay un combate activo en una celda.
     * @param row Fila.
     * @param col Columna.
     * @return Verdadero si hay combate.
     */
    public boolean combatPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == COMBAT_CHAR;
    }

    /**
     * @brief Verifica si se puede pisar una celda.
     * @param row Fila.
     * @param col Columna.
     * @return Verdadero si es posible moverse a la celda.
     */
    private boolean canStepOn(int row, int col) {
        boolean comprobar = posOK(row, col);
        comprobar = comprobar && (monsterPos(row, col) || exitPos(row, col)) ||
                emptyPos(row, col);
        return comprobar;
    }

    /**
     * @brief Actualiza una celda cuando un jugador la abandona.
     * @param row Fila anterior.
     * @param col Columna anterior.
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
     * @brief Convierte una dirección en coordenadas nuevas.
     * @param rowInic Fila inicial.
     * @param colInic Columna inicial.
     * @param direction Dirección del movimiento.
     * @return Nueva posición como arreglo [fila, columna].
     */
    private int[] dir2Pos(int rowInic, int colInic, Directions direction) {
        switch (direction) {
            case UP:
                rowInic -= 1;
                break;
            case DOWN:
                rowInic += 1;
                break;
            case RIGHT:
                colInic += 1;
                break;
            case LEFT:
                colInic -= 1;
                break;
            default:
                break;
        }
        return new int[] { rowInic, colInic }; // FORMA1
    }

    /**
     * @brief Genera una posición aleatoria vacía.
     * @return Arreglo con la fila y columna.
     */
    public int[] randomEmptyPos() {
        final int TAM = 2;
        int[] resultado = new int[TAM];
        int row, col;
        do {
            row = Dice.randomPos(nRows);
            col = Dice.randomPos(nCols);
        } while (!emptyPos(row, col));
        resultado[0] = row;
        resultado[1] = col;
        return resultado; // FORMA2
    }
    
    public void movePlayer(Player p) {
        int row = p.getRow();
        int col = p.getCol();     
        ArrayList<Directions> valid = validMoves(row, col);
        int random_index = Dice.whoStarts(valid.size()); // das igua, haria lo mismo
        Directions dir = valid.get(random_index);
        putPlayer(dir, p);
    }
    
    /**
     * @brief Mueve un jugador en una dirección.
     * @param direction Dirección a moverse.
     * @param player Jugador a mover.
     * @return Monstruo encontrado en la nueva celda (si existe).
     */
    public Monster putPlayer(Directions direction, Player player) {
        int oldRow = player.getRow();
        int oldCol = player.getCol();
        int[] newPos = dir2Pos(oldRow, oldCol, direction);
        Monster monster = putPlayer2D(oldRow, oldCol, newPos[ROW], newPos[COL], player);
        return monster;
    }

    /**
     * @brief Añade un bloque al laberinto en una dirección y longitud especificadas.
     * @param orientation Orientación del bloque (HORIZONTAL o VERTICAL).
     * @param startRow Fila inicial.
     * @param startCol Columna inicial.
     * @param length Longitud del bloque.
     */
    public void addBlock(Orientation orientation, int startRow, int startCol, int length) {
        int incRow, incCol = -1;
        if (orientation == Orientation.VERTICAL) {
            incRow = 1;
            incCol = 0;
        } else {
            incRow = 0;
            incCol = 1;
        }
        int row = startRow;
        int col = startCol;
        while (posOK(row, col) && emptyPos(row, col) && length > 0) {
            labyrinth[row][col] = BLOCK_CHAR;
            length--;
            row += incRow;
            col += incCol;
        }
    }

    /**
     * @brief Actualiza un jugador del laberinto por un fuzzy.
     * @param p El jugador a actualizar.
     */
    public void updatePlayers(FuzzyPlayer p) {
        int row = p.getRow();
        int col = p.getCol();
        if(players[row][col].getNumber() == p.getNumber())
            players[row][col] = p;
    }
    

    /**
     * @brief Devuelve la representación textual del laberinto.
     * @return Cadena con el estado del laberinto.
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
}