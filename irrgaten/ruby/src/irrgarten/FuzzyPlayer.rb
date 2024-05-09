
#encoding: UTF-8

require_relative 'Player'
 
module Irrgarten
  ###############################################################
  class FuzzyPlayer < Player
    def initialize(other)
      copy(other)
    end 
 
    def move(direction, validmoves)
      dir = super(direction, validmoves)
      Dice.next_step(dir, validmoves, getIntelligence)
    end

    def attack
      Dice.intensity(getStrength) + sumWeapons
    end

    def to_string
      "Fuzzy " + super.to_string
    end

    protected
    def defensiveEnergy
      Dice.intensity(getIntelligence) + sumShields
    end
  end
end
