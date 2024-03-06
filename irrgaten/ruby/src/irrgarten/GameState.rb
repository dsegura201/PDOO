
#encoding: UTF-8

module Irrgarten
    class GameState
        def initialize(labyrinth, players, monsters, currentPlayer, winner, log)
            @labyrinth = labyrinth
            @players = players
            @monsters = monsters
            @current_player = currentPlayer
            @winner = winner
            @log = log
        end

        def getLabyrinth
            return @labyrinth
        end

        def getPlayers
            return @players
        end

        def getMonsters
            return @monsters
        end

        def getCurrent_player
            return @current_player
        end

        def getWinner
            return @winner
        end

        def getLog
            return @log
        end
    end
end
