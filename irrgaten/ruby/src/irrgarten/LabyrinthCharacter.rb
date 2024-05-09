
#encoding: UTF-8

module Irrgarten
  class LabyrinthCharacter
    def initialize(name, intelligence, strength, health)
      @name = name
      @intelligence = intelligence
      @strength = strength
      @health = health
      @row = nil
      @col = nil
    end
 
    ###############################################################
    def copy(other)
      @name = other.name
      @intelligence = other.intelligence
      @strength = other.strength
      @health = other.health
      @row = other.row
      @col = other.col
    end

    def dead
      @health <= 0
    end

    protected
    def getIntelligence
      @getIntelligence
    end

    def getStrength
      @strength
    end

    def getHealth
      @health
    end

    def setHealth(health)
      @health = health
    end

    def gotWounded
      @health -=1
    end

    public
    def setPos(row, col)
      @row = row
      @col = col
    end

    def to_string
      "Nombre: " + @nombre.to_s + ", inteligencia: " + @intelligence.to_s + ", fuerza: " + @strength.to_s + ", salud: " + @health.to_s
    end

    attr_reader :name, :row, :col, :intelligence, :strength, :health
  end
end
