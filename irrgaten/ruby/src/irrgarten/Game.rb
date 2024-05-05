
#encoding: UTF-8

require_relative 'Dice'
require_relative 'Player'
require_relative 'Labyrinth'
require_relative 'GameState'
require_relative 'Monster'
require_relative 'Player'
require_relative 'GameCharacter'
require_relative 'FuzzyPlayer'

module Irrgarten
    class Game
        @@MAX_ROUNDS = 10

        def initialize (nplayers)
            @players = Array.new
            @monsters = Array.new
            @currentPlayerIndex = Dice.who_starts(nplayers)
            @log = nil
            (0...nplayers).each do |i|
                player = Player.new(i, Dice.random_intelligence, Dice.random_strength)
                @players << player
            end
            @currentPlayer = @players[@currentPlayerIndex]
            @labyrinth = Labyrinth.new(10, 10, 2, 2)
            configureLabyrinth
            @labyrinth.spreadPlayers(@players)
        end

        def finished
            @labyrinth.haveAWinner
        end

        def nextStep(preferredDirection)
            dead = @currentPlayer.dead
            @log = ""
            if !dead
                direction = actualDirection(preferredDirection)
                if direction != preferredDirection
                    logPlayerNoOrders
                end
                monster = @labyrinth.putPlayer(direction, @currentPlayer)
                if monster == nil
                    logNoMonster
                else
                    winner = combat(monster)
                    manageReward(winner)
                end
            else
                manageResurrection
            end
            endGame = finished
            if !endGame
                nextPlayer
            end
            endGame
        end

        def getGameState
            player = ""
            monster = ""
            (0...@players.length).each do |i|
                player += @players[i].to_s
            end
            (0...@monsters.length).each do |i|
                monster += @monsters[i].to_s
            end
            GameState.new(@labyrinth.toString, player, monster, @currentPlayerIndex,
            @labyrinth.haveAWinner, @log)
        end

        def configureLabyrinth
            @labyrinth.addBlock(Orientation::VERTICAL, 2, 2, 1)
            @labyrinth.addBlock(Orientation::VERTICAL, 3, 1, 2)
            @labyrinth.addBlock(Orientation::HORIZONTAL, 5, 0, 1)
            @labyrinth.addBlock(Orientation::HORIZONTAL, 0, 4, 1)
            monster1 = Monster.new("Monster1", Dice.random_intelligence, Dice.random_strength)
            monster2 = Monster.new("Monster2", Dice.random_intelligence, Dice.random_strength)
            monster3 = Monster.new("Monster3", Dice.random_intelligence, Dice.random_strength)
            @labyrinth.addMonster(3, 6, monster1)
            @labyrinth.addMonster(1, 1, monster2)
            @labyrinth.addMonster(1, 5, monster3)
            @monsters << monster1
            @monsters << monster2
            @monsters << monster3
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
            currentRow = @currentPlayer.row
            currentCol = @currentPlayer.col
            validMoves = @labyrinth.validMoves(currentRow, currentCol)
            output = @currentPlayer.move(preferredDirection, validMoves)
            output
        end

        def combat (monster)
            rounds = 0
            winner = GameCharacter::PLAYER
            playerAttack = @currentPlayer.attack
            lose = monster.defend(playerAttack)
            while !lose && (rounds < @@MAX_ROUNDS)
                winner = GameCharacter::MONSTER
                rounds += 1
                monsterAttack = monster.attack
                lose = @currentPlayer.defend(monsterAttack)
                if !lose
                    playerAttack = @currentPlayer.attack
                    winner = GameCharacter::PLAYER
                    lose = monster.defend(playerAttack)
                end
            end
            logRounds(rounds, @@MAX_ROUNDS)
            winner
        end

        def manageReward (winner)
            if winner == GameCharacter::PLAYER
                @currentPlayer.receiveReward
                logPlayerWon
            else
                logMonsterWon
            end
        end

        ##########################################################
        ##########################################################
        def manageResurrection
            resurrect = Dice.resurrect_player
            if resurrect
                @currentPlayer.resurrect
                p = FuzzyPlayer.new
                @currentPlayer = p.copy(@currentPlayer)
                logResurrected
            else
                logPlayerSkipTurn
            end
        end

        def logPlayerWon
            @log += "El jugador ha ganado la partida!\n"
        end

        def logMonsterWon
            @log += "El monstruo ha ganado la partida!\n"
        end

        def logResurrected
            @log += "El jugador ha resucitado!\n"
        end

        def logPlayerSkipTurn
            @log += "El jugador ha perdido el turno por estar muerto!\n"
        end

        def logPlayerNoOrders
            @log += "El jugador no ha seguido las instrucciones del jugador humano!\n"
        end

        def logNoMonster
            @log += "El jugador se ha movido a una celda vacia o ha sido posible moverse!\n"
        end

        def logRounds(rounds, max)
            @log += "Se han producido un total de #{rounds} de un máximo de #{max} rondas\n"
        end

        private :configureLabyrinth,:nextPlayer,:actualDirection,
                         :combat,:manageReward,:manageResurrection,:logPlayerWon,
                         :logMonsterWon,:logResurrected,:logPlayerSkipTurn,
                         :logPlayerNoOrders, :logNoMonster,:logRounds
    end
end
