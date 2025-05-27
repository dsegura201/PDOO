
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

        def set_pos(row, col)
            @row = row
            @col = col
        end

        def to_string
            "Nombre: " + @name + ", inteligencia: " + @intelligence.to_s + ", fuerza: " + @strength.to_s + ", salud: " + @health.to_s + "\n"
        end

        protected
        def get_intelligence
            @intelligence
        end

        def get_strength
            @strength
        end

        def get_health
            @health
        end

        def set_health(health)
            @health = health
        end

        def got_wounded 
            @health -= 1
        end

        def attack 
            raise NotImplementedError
        end

        def defend 
            raise NotImplementedError
        end

        private_class_method :new

        attr_reader :name, :intelligence, :strength, :health, :row, :col
    end
end