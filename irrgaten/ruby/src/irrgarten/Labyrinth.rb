
#encoding: UTF-8

require_relative 'Player'

module Irrgarten
    class Labyrinth
        @@BLOCK_CHAR='X'
        @@EMPTY_CHAR='-'
        @@MONSTER_CHAR='M'
        @@COMBAT_CHAR='C'
        @@EXIT_CHAR='E'
        @@ROW=0
        @@COL=1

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
            players.each do |i|
                pos = randomEmptyPos
                putPlayer2D(-1, -1, pos[@@ROW], pos[@@COL], i)
            end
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
            (0...@nRows).each do |fila|
                (0...@nCols).each do |col|
                    str += @labyrinth[fila][col].to_s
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
            oldrow = player.row
            oldcol = player.col
            newpos = dir2Pos(oldrow, oldcol, direction)
            monster = putPlayer2D(oldrow, oldcol, newpos[@@ROW], newpos[@@COL], player)
            monster
        end

        def addBlock(orientation, startrow, startcol, length)
            if orientation == Orientation::VERTICAL
                incrow = 1
                inccol = 0
            else
                incrow = 0
                inccol = 1
            end
            row = startrow
            col = startcol
            while posOK(row, col) && emptyPos(row, col) && length > 0
                @labyrinth[row][col] = @@BLOCK_CHAR
                length -= 1
                row += incrow
                col += inccol
            end
        end

        def validMoves (row, col)
            output = Array.new
            if canStepOn(row+1, col)
                output.add(Directions::DOWN)
            end
            if canStepOn(row-1, col)
                output.add(Directions::UP)
            end
            if canStepOn(row, col+1)
                output.add(Directions::RIGHT)
            end
            if canStepOn(row, col-1)
                output.add(Directions::LEFT)
            end
            output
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
                row = Dice.random_pos(@nRows)
                col = Dice.random_pos(@nCols)
            end until emptyPos(row, col) ## until es la negacion de while(!...)
            [row, col]
        end

        def putPlayer2D(oldRow, oldCol, row, col, player)
            output = nil
            if canStepOn(row, col)
                if posOK(oldRow, oldCol)
                    Player p = @players[oldRow][oldCol]
                    if (p == player)
                        updateOldPos(oldRow, oldCol)
                        @players[oldRow][oldCol] = nil
                    end
                end
                monsterPos = monsterPos(row, col)
                if (monsterPos)
                    @labyrinth[row][col] = @@COMBAT_CHAR
                    output = @monsters[row][col]
                else
                    number = player.number
                    @labyrinth[row][col] = number
                end
                @players[row][col] = player
                player.setPos(row, col)
            end
            output
        end

        ##cambiar orden
        private :posOK,:emptyPos,:monsterPos,:exitPos,:combatPos,
                         :canStepOn,:updateOldPos,:dir2Pos,:randomEmptyPos,
                         :putPlayer2D

    end
end
