
#encoding: UTF-8

# revisar pribate creo q estan algunas mal
# cambiar los metodos ya q son del examenP1 y tienen cambioss

require_relative './Dice'
require_relative './Player'
require_relative './Labyrinth'
require_relative './GameState'
require_relative './Monster'
require_relative './Orientation'
require_relative './GameCharacter'
require_relative './FuzzyPlayer'

module Irrgarten
    class Game

        @@MAX_ROUNDS = 10

        def initialize (nplayers)
            @players = Array.new
            @monsters = Array.new
            @current_player_index = Dice.who_starts(nplayers)
            @log = nil
            (0...nplayers).each do |i|
                player = Player.new(i, Dice.random_intelligence, Dice.random_strength)  
                @players << player
            end
            @current_player = @players[@current_player_index]
            @labyrinth = Labyrinth.new(8, 8, 2, 2)
            configure_labyrinth
            @labyrinth.spread_players(@players)
        end

        def finished
            @labyrinth.have_a_winner
        end

        def next_step(preferred_direction)
            dead = @current_player.dead
            @log = ""
            if !dead
                direction = actual_direction(preferred_direction)
                if direction != preferred_direction
                    log_player_no_orders
                end
                monster = @labyrinth.put_player(direction, @current_player)
                if monster == nil
                    log_no_monster
                else
                    winner = combat(monster)
                    manage_reward(winner)
                end
            else
                manage_resurrection
            end
            end_game = finished
            if !end_game
                next_player
            end
            end_game
        end

        def get_game_state
            player = ""
            monster = ""
            #listar todos los tipos de for que hay, incluso el .times!!
            #listar el array con []
            @players.each{ |p| player += p.to_string }
            @monsters.each{ |m| monster += m.to_string }
            GameState.new(@labyrinth.to_string, player, monster, @current_player_index, finished, @log)
        end
 
        def configure_labyrinth 
            @labyrinth.add_block(Orientation::VERTICAL, 2, 2, 1)
            @labyrinth.add_block(Orientation::VERTICAL, 3, 1, 2)
            @labyrinth.add_block(Orientation::HORIZONTAL, 5, 0, 1) 
            @labyrinth.add_block(Orientation::HORIZONTAL, 0, 4, 1)
            monster1 = Monster.new("Monster1", Dice.random_intelligence, Dice.random_strength)   
            @labyrinth.add_monster(3, 6, monster1)
            @monsters << monster1
        end

        def next_player
            if @current_player_index == @players.size-1
                @current_player_index = 0
            else
                @current_player_index += 1
            end
            @current_player = @players[@current_player_index]
        end

        def actual_direction(preferred_direction)
            current_row = @current_player.row
            current_col = @current_player.col
            valid_moves = @labyrinth.valid_moves(current_row, current_col)
            output = @current_player.move(preferred_direction, valid_moves)
            output
        end

        def combat (monster)
            rounds = 0
            winner = GameCharacter::PLAYER
            player_attack = @current_player.attack
            lose = monster.defend(player_attack)
            while !lose && (rounds < @@MAX_ROUNDS)
                winner = GameCharacter::MONSTER
                rounds += 1 
                monster_attack = monster.attack 
                lose = @current_player.defend(monster_attack)
                if !lose
                    player_attack = @current_player.attack
                    winner = GameCharacter::PLAYER
                    lose = monster.defend(player_attack)
                end
            end
            log_rounds(rounds, @@MAX_ROUNDS)
            winner
        end

        def manage_reward(winner)
            if winner == GameCharacter::PLAYER
                @current_player.receive_reward
                log_player_won
            else
                log_monster_won
            end
        end

        def manage_resurrection
            resurrect = Dice.resurrect_player
            if resurrect
                @current_player.resurrect
                log_resurrected
                @current_player = FuzzyPlayer.new(@current_player)
                @players[@current_player_index] = @current_player
                @labyrinth.update_players(@current_player) 
            else
                log_player_skip_turn
            end
        end

        def log_player_won
            @log += "El jugador ha ganado la partida!\n"
        end

        def log_monster_won
            @log += "El monstruo ha ganado la partida!\n"
        end

        def log_resurrected
            @log += "El jugador ha resucitado!\n"
        end

        def log_player_skip_turn
            @log += "El jugador ha perdido el turno por estar muerto!\n"
        end

        def log_player_no_orders
            @log += "El jugador no ha seguido las instrucciones del jugador humano!\n"
        end

        def log_no_monster
            @log += "El jugador se ha movido a una celda vacia o no ha sido posible moverse!\n"
        end

        def log_rounds(rounds, max)
            @log += "Se han producido un total de #{rounds} de un máximo de #{max} rondas\n"
        end

        private :configure_labyrinth,:next_player, :actual_direction,
                         :combat,:manage_reward, :manage_resurrection, :log_player_won,
                         :log_monster_won, :log_resurrected, :log_player_skip_turn,
                         :log_player_no_orders, :log_no_monster, :log_rounds
    end
end
