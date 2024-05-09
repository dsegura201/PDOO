
#encoding: UTF-8
 
require_relative 'Weapon'
require_relative 'Shield'
require_relative 'CombatElement'
require_relative 'LabyrinthCharacter'

module Irrgarten
    class Player < LabyrinthCharacter
        @@MAX_WEAPONS = 2
        @@MAX_SHIELDS = 3
        @@INITIAL_HEALTH = 10
        @@HITS2LOSE = 3

        def initialize (number, intelligence, strength)
            super("Player#" + number.to_s, intelligence, strength, @@INITIAL_HEALTH)
            @number = number
            @consecutiveHITS = 0
            @shields = Array.new
            @weapons = Array.new
        end
 
        ###############################################################
        def copy (other)
            super(other)
            @consecutiveHITS = other.consecutiveHITS
            @weapons = other.weapons
            @shields = other.shields
            @number = other.number
        end

        def resurrect
            setHealth(@@INITIAL_HEALTH)
            @shields = Array.new
            @weapons = Array.new
            @consecutiveHITS = 0
        end

        def getNumber
            @number
        end

        def move(direction, validMoves)
            size = validMoves.size
            contained = validMoves.include?(direction)
            if size > 0 && !contained
                firstElement = validMoves[0]
                firstElement
            else
                direction
            end
        end

        def attack
            getStrength + sumWeapons
        end

        def defend(receivedAttack)
            manageHit(receivedAttack)
        end

        protected
        def defensiveEnergy
            @intelligence + sumShields
        end

        def sumWeapons
            sum = 0
            (0...@weapons.length).each do |i|
                sum += @weapons[i].attack
            end
            return sum
        end

        def sumShields
            sum = 0
            (0...@shields.length).each do |i|
                sum += @shields[i].protect
            end
            return sum
        end

        public
        def receiveReward
            wReward = Dice.weapons_reward
            sReward = Dice.shields_reward
            (0...wReward).each do |i|
                wnew = newWeapon
                receiveWeapon(wnew)
            end
            (0...sReward).each do |i|
                snew = newShield
                receiveShields(snew)
            end
            extraHealth = Dice.health_reward
            @health += extraHealth
        end

        def to_string
            weapons = ""
            shields = ""
            (0...@weapons.size).each do |i|
                weapons += @weapons[i].to_s
            end
            (0...@shields.size).each do |i|
                shields += @shields[i].to_s
            end
            super.to_string + "\n[" + weapons + "]\n[" + shields + "]" + "\n"
        end

        def receiveWeapon(w)
            (0...@weapons.size).each do |i|
                wi = @weapons[i]
                discard = wi&.discard
                if discard
                    @weapons.delete(wi)
                end
            end
            size = @weapons.size
            if size < @@MAX_WEAPONS
                @weapons << w
            end
        end

        def receiveShields(s)
            (0...@shields.size).each do |i|
                si = @shields[i]
                discard = si&.discard
                if discard
                    @shields.delete(si)
                end
            end
            size = @shields.size
            if size < @@MAX_SHIELDS
                @shields << s
            end
        end

        def newWeapon
            Weapon.new(Dice.weapon_power, Dice.uses_left)
        end

        def newShield
            Shield.new(Dice.shield_power, Dice.uses_left)
        end

        def manageHit(receivedAttack)
            defense = defensiveEnergy
            if defense < receivedAttack
                gotWounded
                inConquested
            else
                resetHits
            end
            lose = false
            if @consecutiveHITS == @@HITS2LOSE || dead
                resetHits
                lose = true
            else
                lose = false
            end
            lose
        end

        def resetHits
            @consecutiveHITS = 0
        end

        def inConquested
            @consecutiveHITS += 1
        end

        def number
            @number 
        end

        attr_reader :consecutiveHITS, :weapons, :shields, :number, :row, :col

        private :receiveWeapon,:receiveShields,:newWeapon,:newShield,
        :manageHit,:resetHits,:inConquested
    end
end
