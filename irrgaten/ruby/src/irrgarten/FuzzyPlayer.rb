
#encoding: UTF-8

module Irrgarten
  class FuzzyPlayer < Player

    def self.copy(other)
      #super(other)
    end

    ############################################################
    ############################################################
    def move(direction, validmoves)

    end

    ############################################################
    ############################################################
    def attack


    end

    def to_string
      "Fuzzy " + super.to_string
    end

    ############################################################
    ############################################################
    protected
    def defensiveEnergy


    end
  end
end
