
#encoding: UTF-8 

require_relative '../Labyrinth'
require_relative '../Player'
require_relative '../FuzzyPlayer'
require_relative '../Directions'
require_relative '../Dice'

module Prueba
    class FuzzyPlayerGoneNuts < Irrgarten::FuzzyPlayer
        @@ARRIBA = Irrgarten::Directions::UP
        def initialize(other)
            super(other)
            @veces_comportamiento = 0
            @veces_arriba = 0
            @veces_comportamiento += 1
        end
        def move(direction, validMoves)
            if Irrgarten::Dice.metodoExamen
                super(direction, validMoves)
            else
                super(@@ARRIBA, validMoves)
                @veces_arriba += 1
            end
        end
    end

    class Examen
        def initialize
            ##
            lab = Irrgarten::Labyrinth.new(3, 3, 0, 0)
            player = Irrgarten::Player.new(0, Irrgarten::Dice.random_intelligence, Irrgarten::Dice.random_strength)  
            lab.putPlayer2D(-1, -1, 2, 2, player)
            player = Irrgarten::FuzzyPlayer.new(player)
            lab.updatePlayers(player)
            puts lab.to_string
            ##
            player = FuzzyPlayerGoneNuts.new(player)
            validMoves = [Irrgarten::Directions::UP, Irrgarten::Directions::DOWN, Irrgarten::Directions::RIGHT, Irrgarten::Directions::LEFT]
            20.times do 
                player.move(Irrgarten::Directions::UP, validMoves)
            end
            puts player.inspect
            ##
        end
    end
end

Prueba::Examen.new