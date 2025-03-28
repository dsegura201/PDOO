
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

        def move (direction, valid_moves) 
            size = valid_moves.size
            contained = valid_moves.include?(direction)
            dir = direction
            if size > 0 || !contained
                dir = valid_moves[0]
            end
            dir
        end

        def set_pos(row, col)
            @row = row
            @col = col 
        end

        def dead
            @health <= 0
        end

        def attack
            @strength + sum_weapons
        end

        def defend(received_attack)
            manage_hit(received_attack)
        end

        def receive_reward
            w_reward = Dice.weapons_reward
            s_reward = Dice.shields_reward
            (0...wreward).each do |i|
                wnew = new_weapon
                receive_weapon(wnew)
            end
            (0...s_reward).each do |i|
                snew = new_shield
                receive_shield(snew)
            end
            extra_health = Dice.health_reward
            health += extra_health
        end

        def receive_weapon(w)
            (0...@weapons.size).each do |i|
                wi = @weapons[i]
                discard = wi.discard
                if discard
                    @weapons.delete(wi)
                end
            end
            size = @weapons.size
            if size < @@MAX_WEAPONS
                @weapons << w 
            end
        end

        def receive_shield(s)
            (0...@shields.size).each do |i|
                si = @shields[i]
                discard = si.discard
                if discard
                    @shields.delete(si)
                end
            end
            size = @shields.size
            if size < @@MAX_SHIELDS
                @shields << s
            end
        end

        def manage_hit(received_attack)
            defense = defensive_energy
            lose = false
            is_dead = dead
            if defense < received_attack
                got_wounded
                inc_consecutive_hits
            else
                reset_hits
            end
            if consecutive_hits == @@HITS2LOSE || is_dead 
                reset_hits
                lose = true 
            end
            lose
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


        public String toString() {
        String armas = "";
        String escudos = "";
        for (int i = 0; i < weapons.size(); i++) {
            armas += weapons.get(i).toString();
        }
        for (int i = 0; i < shields.size(); i++) {
            escudos += shields.get(i).toString();
        }
        return "Nombre: " + name +
               "ID: " + number +
               "Fuerza: " + strength +
               "Inteligencia: " + intelligence +
               "Salud: " + health +
               "Armas: " + armas + 
               "Escudos: " + escudos +"\n";

        def to_string
            str = ""
            armas = ""
            escudos = ""
            (0...@weapons.size).each do |i|
                armas += @weapons[i].to_s
            end
            (0...@shields.size).each do |i|
                escudos += @shields[i].to_s
            end
            str += "Nombre: #{@name}, " 
            str += "ID: #{@number}, " 
            str += "Fuerza: #{@strength}, "
            str += "Salud: #{@health}, "
            str += "Inteligencia: #{@intelligence}, " 
            str += "Armas: #{armas}, " 
            str += "Escudos: #{escudos} \n" 
            str 
        end

        attr_reader :number, :row, :col

        private :receive_weapon, :receive_shield, :new_weapon, :new_shield, 
        :sum_weapons, :sum_shields, :manage_hit, :reset_hits, :got_wounded, :inc_consecutive_hits
    end
end