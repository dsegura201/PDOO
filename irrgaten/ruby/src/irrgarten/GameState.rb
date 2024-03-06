
#encoding: UTF-8

module Irrgarten
    class GameState
        def initialize(labyrinth, players, monsters, currentPlayer, winner, log)
            @labyrinth = labyrinth
            @players = players
            @monsters = monsters
            @currentPlayer = currentPlayer
            @winner = winner
            @log = log
        end
        # los getters se pueden hacer con atrreader o algo asi, no se
    end
end