
#encoding: UTF-8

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
            @players[@exitrow][@exitcol] != nil
        end

        def spread_players(players)
        end

        def add_monster(row, col, monster)
            if pos_ok(row, col) && empty_pos(row, col)
                @labyrinth[row][col] = @@MONSTER_CHAR
                @monsters[row][col] = monster
                monster.set_pos(row, col) # importante
            end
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
            comprobar = pos_ok(row, col) 
            #revisar parentesis!!!
            comprobar = comprobar && (monster_pos(row, col) || exit_pos(row, col)) ||
                empty_pos(row, col)
            comprobar
        end

        def update_old_pos
            if pos_ok(row, col)
                if combat_pos(row, col)
                    @labyrinth[row][col] = @@MONSTER_CHAR
                else
                    @labyrinth[row][col] = @@EMPTY_CHAR
                end
            end
        end

        def dir2_pos(row_inic, col_inic, direction)
            case direction
                when :up
                row_inic -= 1
                when :down
                row_inic += 1
                when :right
                col_inic += 1
                when :left
                col_inic -= 1
            end
            [row_inic, col_inic]
        end

        def random_empty_pos
            #!!!!
            resultado = []
            # Repetir mientras que NO sea vacia
            begin
                row = Dice.random_pos(@nrows)
                col = Dice.random_pos(@ncols)
            end while !empty_pos(row, col)
            #!!!!
            resultado << row
            resultado << col
            resultado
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
    end
end 