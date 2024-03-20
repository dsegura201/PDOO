
#encoding: UTF-8

require_relative 'Player'

module Irrgarten
    class Labyrinth
        @@BLOCK_CHAR = 'X'
        @@EMPTY_CHAR = '-'
        @@MONSTER_CHAR = 'M'
        @@COMBAT_CHAR = 'C'
        @@EXIT_CHAR = 'E'
        @@ROW = 0
        @@COL = 1

        def initialize(nRows, nCols, exitRow, exitCol)
            @nRows = nRows
            @nCols = nCols
            @exitCol = exitCol
            @exitRow = exitRow
            @labyrinth = Array.new(@nRows) {
                Array.new(@nCols, @@EMPTY_CHAR)
            }
            @monsters = Array.new(@nRows) {
                Array.new(@nCols, nil)
            }
            @players = Array.new(@nRows) {
                Array.new(@nCols, nil)
            }
            @labyrinth[exitRow][exitCol] = @@EXIT_CHAR
        end


        def spreadPlayers (players)
        end

        def haveAWinner
            winner = false
            if @players[@exitRow][@exitCol] != nil
                winner = true
            end
            winner
        end

        def toString
            str = ""
            (0...@nRows).each do |i|
                (0...@nCols).each do |j|
                    str += @labyrinth[i][j]
                    str += " "
                end
                str += "\n"
            end
            str
        end

        def addMonster (row, col, monster)
            if posOK(row, col)
                if @labyrinth[row][col] == @@EMPTY_CHAR
                    @labyrinth[row][col] = @@MONSTER_CHAR
                    @monsters[row][col] = monster
                    monster.setPos(row, col)
                end
            end
        end

        def putPlayer (direction, player)
        end

        def addBlock (orientation, startRow, startCol, length)
        end

        def validMoves (row, col)
        end

        def posOK (row, col)
            (row >= 0 && row < @nRows) && (col >= 0 && col < @nCols)
        end

        def emptyPos (row, col)
            posOK(row, col) && @labyrinth[row][col] == @@EMPTY_CHAR
        end

        def monsterPos (row, col)
            posOK(row, col) && @labyrinth[row][col] == @@MONSTER_CHAR
        end

        def exitPos (row, col)
            posOK(row, col) && @labyrinth[row][col] == @@EXIT_CHAR
        end

        def combatPos (row, col)
            return posOK(row, col) && labyrinth[row][col] == @@COMBAT_CHAR
        end

        def canStepOn (row, col)
            return posOK(row, col) && emptyPos(row, col) || monsterPos(row, col) || exitPos(row, col)
        end

        def updateOldPos (row, col)
            if posOK(row, col)
                if combatPos(row, col)
                    @labyrinth[row][col] = @@MONSTER_CHAR
                else
                    @labyrinth[row][col] = @@EMPTY_CHAR
                end
            end
        end

        def dir2Pos(row, col, direction)
            case direction
                when Directions::UP # si fuera otro module haria module::class::UP
                    row -= 1
                when Directions::DOWN # los :: son de ruby, el . de java(ver main)
                    row += 1
                when Directions::RIGHT # Irrgarten::Directions::RIGHT si otro module
                    col += 1
                when Directions::LEFT # ojo! con el require
                    col -= 1
            end
            return [row, col]
        end

        def randomEmptyPos
            begin
                row = Dice.randomPos(@nrows)
                col = Dice.randomPos(@ncols)
            end until emptyPos(row, col) ## until es la negacion de while(!...)
            [row, col]
        end

        def putPlayer2D (oldRow, oldCol, row, col, player)
        end

        ##cambiar orden
        private :posOK,:emptyPos,:monsterPos,:exitPos,:combatPos,
                         :canStepOn,:updateOldPos,:dir2Pos,:randomEmptyPos,
                         :putPlayer2D
    end
end
