
#encoding: UTF-8

module Irrgarten
    class Monster
        @@INITIAL_HEALTH = 5

        def initialize(name, intelligence, strength)
            @name = name;
            @intelligence = intelligence;
            @strength = strength;
            @health = @@INITIAL_HEALTH;
        end

        def dead
            @health <= 0
        end

        def attack
            Dice.intensity(@strength);
        end

        def setPos (row, col)
            @row = row
            @col = col
        end

        def getRow
            @row
        end

        def getCol
            @col
        end

        def toString
            str = ""
            str += "Nombre: #{@name}, "
            str += "Inteligencia: #{@intelligence}, "
            str += "Fuerza: #{@strength}, "
            str += "Salud: #{@health}\n"
            str
        end

        def gotWounded
            @health-=1
        end

        def defend (receivedAttack)
            isDead = dead
            if !isDead
                defensiveEnergy = Dice.intensity(@intelligence)
                if defensiveEnergy < receivedAttack
                    gotWounded
                    isDead = dead
                end
            end
            isDead;
        end
    end
end
