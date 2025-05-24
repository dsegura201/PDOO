
#encoding: UTF-8

require_relative './Player'

module Irrgarten    
    class Labyrinth
        @@BLOCK_CHAR = 'X';
        @@EMPTY_CHAR = '-';
        @@MONSTER_CHAR = 'M';
        @@COMBAT_CHAR = 'C';
        @@EXIT_CHAR = 'E';
        @@ROW = 0;
        @@COL = 1;
        def initialize(nrows, ncols, exitrow, exitcol)
            @nrows = nrows
            @ncols = ncols
            @exitrow = exitrow
            @exitcol = exitcol
            @players = Array.new(@nrows) {
                Array.new(@ncols, nil)
            }
            @monsters = Array.new(@nrows) {
                Array.new(@ncols, nil)
            }
            @labyrinth = Array.new(@nrows) {
                Array.new(@ncols, @@EMPTY_CHAR)
            }
            @labyrinth[@exitrow][@exitcol] = @@EXIT_CHAR
        end

        def have_a_winner
            winner = false
            if @players[@exitrow][@exitcol] != nil
                winner = true 
            end
            winner
        end 
 
        def spread_players(players)
            players.each do |player|   
                pos = random_empty_pos
                put_player2D(-1, -1, pos[@@ROW], pos[@@COL], player)
            end
        end
        
        def add_block(orientation, start_row, start_col, length)
            if orientation == Orientation::VERTICAL  
                inc_row = 1
                inc_col = 0
            else
                inc_row = 0
                inc_col = 1
            end
            row = start_row
            col = start_col
            while pos_ok(row, col) && empty_pos(row, col) && length > 0
                @labyrinth[row][col] = @@BLOCK_CHAR
                length -= 1
                row += inc_row
                col += inc_col
            end
        end

        def put_player2D(old_row, old_col, row, col, player)
            output = nil
            if can_step_on(row, col)
                if pos_ok(old_row, old_col)
                    p = @players[old_row][old_col]
                    if p == player
                        update_old_pos(old_row, old_col)
                        @players[old_row][old_col] = nil
                    end
                end
                monster_position = monster_pos(row, col)
                if (monster_position)
                    @labyrinth[row][col] = @@COMBAT_CHAR
                    output = @monsters[row][col]
                else
                    number = player.number 
                    @labyrinth[row][col] = number
                end
                @players[row][col] = player
                player.set_pos(row, col)
            end
            output
        end

        def put_player(direction, player)
            old_row = player.row
            old_col = player.col 
            new_pos = dir2_pos(old_row, old_col, direction)
            monster = put_player2D(old_row, old_col, new_pos[@@ROW], new_pos[@@COL], player)
            monster
        end

        def add_monster(row, col, monster)
            if pos_ok(row, col) && empty_pos(row, col)
                @labyrinth[row][col] = @@MONSTER_CHAR
                @monsters[row][col] = monster
                monster.set_pos(row, col) # importante
            end
        end 

        def valid_moves(row, col)
            output = Array.new
            if can_step_on(row + 1, col)
                output << (Directions::DOWN) 
            end
            if can_step_on(row - 1, col)
                output << (Directions::UP) 
            end
            if can_step_on(row, col + 1)
                output << (Directions::RIGHT)
            end
            if can_step_on(row, col - 1)
                output << (Directions::LEFT)
            end
            output
        end

        def pos_ok(row, col) 
            (row >= 0 && row < @nrows) && (col >= 0 && col < @ncols)
        end

        def empty_pos(row, col)
            pos_ok(row, col) && @labyrinth[row][col] == @@EMPTY_CHAR
        end

        def monster_pos(row, col) 
            pos_ok(row, col) && @labyrinth[row][col] == @@MONSTER_CHAR
        end

        def exit_pos(row, col) 
            pos_ok(row, col) && @labyrinth[row][col] == @@EXIT_CHAR 
        end

        def combat_pos(row, col) 
            pos_ok(row, col) && @labyrinth[row][col] == @@COMBAT_CHAR 
        end

        def can_step_on(row, col)
            pos_ok(row, col) && empty_pos(row, col) || monster_pos(row, col) || exit_pos(row, col)
        end

        def update_old_pos(row, col)
            if pos_ok(row, col)
                if combat_pos(row, col)
                    @labyrinth[row][col] = @@MONSTER_CHAR
                else
                    @labyrinth[row][col] = @@EMPTY_CHAR
                end
            end
        end

        def update_players(old_player)
            row = old_player.row
            col = old_player.col
            if(@players[row][col].number == old_player.number)
                @players[row][col] = old_player
            end
        end

        def dir2_pos(row_inic, col_inic, direction)
            case direction
                when Directions::UP
                    row_inic -= 1
                when Directions::DOWN
                    row_inic += 1
                when Directions::RIGHT
                    col_inic += 1
                when Directions::LEFT
                    col_inic -= 1
            end
            [row_inic, col_inic]
        end

        def random_empty_pos
            #resultado = []
            # Repetir mientras que NO sea vacia
            begin
                row = Dice.random_pos(@nrows)
                col = Dice.random_pos(@ncols)
            end until empty_pos(row, col)
            #resultado << row
            #resultado << col
            #resultado
            [row, col]
        end

        def to_string
            str = ""
            (0...@nrows).each do |i|
                (0...@ncols).each do |j|
                    str += @labyrinth[i][j].to_s
                    str += " "
                end
                str += "\n"
            end 
            str
        end 

        private :pos_ok, :empty_pos, :monster_pos, :exit_pos, :combat_pos, 
        :can_step_on, :update_old_pos, :dir2_pos, :random_empty_pos, :put_player2D
    end
end 