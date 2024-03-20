
#encoding: UTF-8

require_relative 'Dice'
require_relative 'Player'
require_relative 'Labyrinth'
require_relative 'GameState'
require_relative 'Monster'
require_relative 'Player'
require_relative 'GameCharacter'

module Irrgarten
    class Game
        @@MAX_ROUNDS = 10

        def initialize (nplayers)
            @players = Array.new
            @monsters = Array.new
            @currentPlayerIndex = Dice.who_starts(nplayers)
            log = ""
            #################################################################################
            (0..nplayers).each do |i|
                player = Player.new(i, Dice.random_intelligence, Dice.random_strength)
                @players << player
            end
            #################################################################################
            @currentPlayer = @players[@currentPlayerIndex]
            @labyrinth = Labyrinth.new(10, 10, 2, 3)
            configureLabyrinth()
            @labyrinth.spreadPlayers(@players)
        end

        def finished()
            @labyrinth.haveAWinner;
        end

        def nextStep (preferredDirection)
        end

        def getGameState
            player = ""
            monster = ""
            (0..@players.length).each do |i|
                player += @players[i].to_s
            end
            (0..@monsters.length).each do |i|
                monster += @monsters[i].to_s
            end
            GameState.new(@labyrinth.toString, player, monster, @currentPlayerIndex,
            @labyrinth.haveAWinner, @log)
        end

        def configureLabyrinth
        end

        def nextPlayer
            if @currentPlayerIndex == @players.size-1
                @currentPlayerIndex = 0
            else
                @currentPlayerIndex += 1
            end
            @currentPlayer = @players[@currentPlayerIndex]
        end


        def actualDirection (preferredDirection)
        end

        def combat (monster)
        end

        def manageReward (winner)
        end

        def manageResurrection ()
        end

        def logPlayerWon ()
            @log += "El jugador ha ganado la partida!\n"
        end

        def logMonsterWon ()
            @log += "El monstruo ha ganado la partida!\n"
        end

        def logResurrected ()
            @log += "El jugador ha resucitado!\n"
        end

        def logPlayerSkipTurn ()
            @log += "El jugador ha perdido el turno por estar muerto!\n"
        end

        def logPlayerNoOrders ()
            @log += "El jugador no ha seguido las instrucciones del jugador humano!\n"
        end

        def logNoMonster ()
            @log += "El jugador se ha movido a una celda vacia o ha sido posible moverse!\n"
        end

        def log_rounds(rounds, max)
            @log += "Se han producido un total de #{rounds} de un máximo de #{max} rondas\n"
        end

        ##cambiar orden
        private :configureLabyrinth,:nextPlayer,:actualDirection,
                         :combat,:manageReward,:manageResurrection,:logPlayerWon,
                         :logMonsterWon,:logResurrected,:logPlayerSkipTurn,:logPlayerNoOrders,
                         :logNoMonster,:log_rounds
    end
end
