
#encoding: UTF-8

module Irrgarten
    class Weapon
        def initialize (power, uses)
            @power = power
            @uses = uses
        end

        def attack

        end

        def discard

        end

        def toString
            return "W[ " + @power + ", " + @uses + "]"
        end
    end
end
