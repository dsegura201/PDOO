
#encoding: UTF-8

require_relative 'Weapon'
require_relative 'Shield'

module Irrgarten
    class Player
        @@MAX_WEAPONS = 2
        @@MAX_SHIELDS = 3
        @@INITIAL_HEALTH = 10
        @@HITS2LOSE = 3
        @consecutiveHITS = 0

        def initialize (number, intelligence, strength)
            @number = number
            @intelligence = intelligence
            @strength = strength
            @name = "Player ##{number}"
            @shields = Array.new
            @weapons = Array.new
            @health = @@INITIAL_HEALTH
        end

        def resurrect
            @health = @@INITIAL_HEALTH
            @shields = Array.new
            @weapons = Array.new
            @consecutiveHITS = 0
        end

        def setPos(row, col)
            @row = row
            @col = col
        end

        def dead
            @health <= 0
        end

        def move(direction, validMoves)
            size = validMoves.size
            ##########################contains##########################
            contained = validMoves.include?(direction)
            if size > 0 && !contained
                firstElement = validMoves[0]
                firstElement
            else
                direction
            end
        end

        def attack
            @strength + sumWeapons
        end

        def defend(receivedAttack)
            manageHit(receivedAttack)
        end


        def defensiveEnergy
            @intelligence + sumShields
        end

        def receiveReward
            wReward = Dice.weaponsReward
            sReward = Dice.shieldsReward
            (0...wReward).each do |i|
                wnew = newWeapon
                receiveWeapon(wnew)
            end
            (0...sReward).each do |i|
                snew = newShield
                receiveShields(snew)
            end
            extraHealth = Dice.healthReward
            #############################################################
            @health += extraHealth # en ruby no hay ++
        end

        def to_string
            str = ""
            str += "Nombre: #{@name}, "
            str += "ID: #{@number}, "
            str += "Inteligencia: #{@intelligence}, "
            str += "Fuerza: #{@strength}, "
            str += "Salud: #{@health}, "
            weapons = ""
            shields = ""
            (0..@weapons.length).each do |i|
                weapons += @weapons[i].to_s
            end
            (0..@shields.length).each do |i|
                shields += @shields[i].to_s
            end
            str += "Weapons: #{weapons}, "
            str += "Shields: #{shields}\n"
            str
        end

        def receiveWeapon(w)
            (0...@weapons.size).each do |i|
                wi = @weapons[i]
                discard = wi.discard
                if discard
                    @weapons.remove(wi)
                end
            end
            size = @weapons.size
            if size < @@MAX_WEAPONS
                @weapons << w
            end
        end

        def receiveShields(s)
            (0...@shields.size).each do |i|
                si = @weapons[i]
                discard = si.discard
                if discard
                    @shields.remove(si)
                end
            end
            size = @shields.size
            if size < @@MAX_SHIELDS
                @shields << s
            end
        end

        def newWeapon
            Weapon.new(Dice.weaponPower, Dice.usesLeft)
        end

        def newShield
            Shield.new(Dice.shieldPower, Dice.usesLeft)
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

        def managehit(receivedAttack)
            defense = defensiveEnergy
            if defense < receivedAttack
                getWounded
                inConquested
            else
                resetHits
            end
            lose
            if @consecutiveHITS == @@HITS2LOSE || dead
                resetHits
                lose = true
            else
                lose = false
            end
            lose
        end

        def resetHits
            @consecutivehits=0
        end

        def getWounded
            @health-=1
        end

        def inConquested
            @consecutivehits+=1
        end

        def getNumber
            @number
        end

        attr_reader :number

        ##cambiar orden
        private :receiveWeapon,:receiveShields,:newWeapon,:newShield,
        :sumWeapons,:sumShields,:managehit,:resetHits,:getWounded,:inConquested
    end
end
