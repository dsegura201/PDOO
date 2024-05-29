
#encoding: UTF-8

module Irrgarten
    class Monster < LabyrinthCharacter
        @@INITIAL_HEALTH = 5

        def initialize(name, intelligence, strength)
            super(name, intelligence, strength, @@INITIAL_HEALTH)
        end

        def attack
            Dice.intensity(@strength)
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
            isDead
        end
    end
end
