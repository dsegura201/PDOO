
#encoding: UTF-8

require_relative 'Player' 

module Irrgarten
    class FuzzyPlayer < Irrgarten::Player

        def initialize(other)
            copy(other)
        end

        def move(direction, valid_moves)
            dir = super
            Dice.next_step(dir, valid_moves, @intelligence)
        end

        def attack 
            Dice.intensity(@strength) + sum_weapons
        end

        def to_string
            "(Fuzzy!)" + super 
        end

        protected 
        def defensive_energy 
            Dice.intensity(@intelligence) + sum_shields
        end
    end
end