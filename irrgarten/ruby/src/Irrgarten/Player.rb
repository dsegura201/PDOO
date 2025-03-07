
#encoding: UTF-8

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
            @strength + sum_weapons
        end

        def defend(received_attack)
            manage_hit(received_attack)
        end


        attr_reader :number, :row, :col

        private :receive_weapon, :receive_shields, :new_weapon, :new_shield, 
        :sum_weapons, :sum_shields, :manage_hit, :reset_hits, :got_wounded, :in_conquested
    end
end