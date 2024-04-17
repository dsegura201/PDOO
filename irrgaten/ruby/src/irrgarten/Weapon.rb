
#encoding: UTF-8

module Irrgarten
    class Weapon
        def initialize(power, uses)
            @power = power
            @uses = uses
        end

        def attack
            if (@uses > 0) then
                @uses -= 1
                return @power
            else
                return 0
            end
        end

        def discard
            return Dice.discard_element(@uses)
        end

        def to_s
            return "W[#{@power}, #{@uses}]"
        end
    end
end
