
#encoding: UTF-8

module Irrgarten
    class Monster
        @@INITIAL_HEALTH = 5
        def initialize(name, intelligence, strength)
            @name = name
            @intelligence = intelligence
            @strength = strength
            @health = @@INITIAL_HEALTH
            @row = nil
            @col = nil
        end

        def dead
            @health <= 0
        end

        def attack
            Dice.intensity(@strength)
        end

        def set_pos(row, col)
            @row = row
            @col = col
        end

        def defend (received_attack)
            is_deaad = isDead
            if !is_dead
                defensive_energy = Dice.intensity(@intelligence)
                if defensive_energy < received_attack
                    got_wounded
                    is_dead = dead 
                end
            end
            is_dead
        end
        
        #private: pone a todos privados que haya por abajo
        def got_wounded
            @health -= 1
        end

        def defend(received_attack)
            true
        end

        def to_string
            str = ""
            str += "Nombre: #{@name}, " 
            str += "Inteligencia: #{@intelligence}, " 
            str += "Fuerza: #{@strength}, " 
            str += "Salud: #{@health}\n"
            str 
        end
        
        attr_reader :row, :col 
        
        private :got_wounded
    end
end