
#encoding: UTF-8

require_relative 'Weapon'

module Irrgarten
    class Player
        @@MAX_WEAPONS = 2 
        @@MAX_SHIELDS = 3
        @@INITIAL_HEALTH = 10
        @@HITS2LOSE = 3

        def initialize(number, intelligence, strength)
            @number = number
            @intelligence = intelligence
            @strength = strength    
            @consecutive_hits = 0
            @name = "Player ##{number}"
            @health = @@INITIAL_HEALTH
            @row = nil
            @col = nil 
            @shields = Array.new
            @weapons = Array.new
        end 

        def resurrect
            @shields.clear 
            @wepons.clear
            @health = @@INITIAL_HEALTH
            @consecutive_hits = 0
        end

        def set_pos(row, col)
            @row = row
            @col = col 
        end

        def dead
            @health <= 0
        end

        def attack
            good_luck = Dice.luck
            factor = 0
            if good_luck
                factor = Dice.good_luck
            else
                factor = Dice.bad_luck
            end
            if factor < 0
                factor = 0
            end
            puts "Factor: "
            puts factor
            @strength + sum_weapons + factor
        end

        def defend(received_attack)
            manage_hit(received_attack)
        end

        # metodo receiveReward
        # metodo receiveWeapon
        # metodo receiveShield

        def manage_hit(received_attack)
            false
        end

        def new_weapon
            w = Weapon.new(Dice.weapon_power, Dice.uses_left)
            @weapons << w
            w
        end

        def new_shield
            s = Shield.new(Dice.shield_power, Dice.uses_left)
            s
        end

        def defensive_energy
            @intelligence + sum_shields
        end

        def reset_hits
            @consecutive_hits = 0
        end

        def got_wounded
            @health -= 1
        end

        def inc_consecutive_hits
            @consecutive_hits += 1
        end

        def sum_weapons
            sum = 0.0
            # ver times
            (0...@weapons.length).each do |i|
                sum += @weapons[i].attack
            end
            sum
        end   

        def sum_shields
            sum = 0.0
            # ver times
            (0...@shields.length).each do |i|
                sum += @shields[i].protect
            end
            sum
        end   

        def to_string
            str = ""
            str += "Nombre: #{@name}, " 
            str += "Inteligencia: #{@intelligence}, " 
            str += "Fuerza: #{@strength}, "
            str += "Suma armas: #{sum_weapons}, " 
            str += "Salud: #{@health}\n"
            str 
        end

        attr_reader :number, :row, :col

        #private :receive_weapon, :receive_shields, :new_weapon, :new_shield, 
        #:sum_weapons, :sum_shields, :manage_hit, :reset_hits, :got_wounded, :in_conquested
    end
end