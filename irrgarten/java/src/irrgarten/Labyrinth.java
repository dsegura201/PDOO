
package irrgarten;

import java.util.ArrayList;

public class Labyrinth { 

    private static final char BLOCK_CHAR = 'X';
    private static final char EMPTY_CHAR = '-';
    private static final char MONSTER_CHAR = 'M';
    private static final char COMBAT_CHAR = 'C';
    private static final char EXIT_CHAR = 'E';
    private static final int ROW = 0;
    private static final int COL = 1;

    private int nRows;
    private int nCols;
    private int exitRow;
    private int exitCol;

    private Player[][] players; // aqui se declara
    private Monster[][] monsters;
    private char[][] labyrinth;

    public Labyrinth(int nRows, int nCols, int exitRow, int exitCol) {
        this.nRows = nRows;
        this.nCols = nCols;
        this.exitRow = exitRow;
        this.exitCol = exitCol;
        players = new Player[nRows][nCols]; // aqui se inicializa
        monsters = new Monster[nRows][nCols];
        labyrinth = new char[nRows][nCols];
        for (int i = 0; i < nRows; i++) {
            for (int j = 0; j < nCols; j++) {
                labyrinth[i][j] = EMPTY_CHAR;
            }
        }
        labyrinth[exitRow][exitCol] = EXIT_CHAR;
    }

    public boolean haveAWinner() {
        return players[exitRow][exitCol] != null;
    }

    // PR3
    public void spreadPlayers(ArrayList<Player> players) {
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            int[] pos = randomEmptyPos();
            putPlayer2D(-1, -1, pos[ROW], pos[COL], p);
        }
    }

    // PR3
    // Desde una fila y col y me muevo a otra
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

    public void addMonster(int row, int col, Monster monster) {
        if (posOK(row, col) && emptyPos(row, col)) {
            labyrinth[row][col] = MONSTER_CHAR;
            monsters[row][col] = monster;
            monster.setPos(row, col); // importante
        }
    }

    // PR3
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

    // PR3

    private boolean posOK(int row, int col) {
        return (row >= 0 && row < nRows) && (col >= 0 && col < nCols);
    }

    private boolean emptyPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EMPTY_CHAR;
    }

    public boolean monsterPos(int row, int col) {
        // o monsters[row][col] != null (verlo en el resuelto)
        return posOK(row, col) && labyrinth[row][col] == MONSTER_CHAR;
    }

    public boolean exitPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EXIT_CHAR;
    }

    public boolean combatPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == COMBAT_CHAR;
    }

    private boolean canStepOn(int row, int col) {
        boolean comprobar = posOK(row, col);
        comprobar = comprobar && (monsterPos(row, col) || exitPos(row, col)) ||
                emptyPos(row, col);
        return comprobar;
    }

    // El método es llamado cuando un jugador abandona una casilla y se
    // encarga de dejar la casilla que se abandona en el estado correcto.
    private void updateOldPos(int row, int col) {
        if (posOK(row, col)) {
            if (combatPos(row, col))
                labyrinth[row][col] = MONSTER_CHAR;
            else
                labyrinth[row][col] = EMPTY_CHAR;
        }
    }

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
 
    // Desde una fila y col y un movimiento me muevo
    public Monster putPlayer(Directions direction, Player player) {
        int oldRow = player.getRow();
        int oldCol = player.getCol();
        int[] newPos = dir2Pos(oldRow, oldCol, direction);
        Monster monster = putPlayer2D(oldRow, oldCol, newPos[ROW], newPos[COL], player);
        return monster;
    }

    public void addBlock(Orientation orientation, int startRow, int startCol, int length) {
        int incRow, incCol = -1;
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
            length--;
            row += incRow;
            col += incCol;
        }
    }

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