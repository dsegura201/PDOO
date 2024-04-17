
#encoding: UTF-8

module Irrgarten
    class Shield
        def initialize(protection, uses)
            @protection = protection
            @uses = uses
        end

        def protect
            if (@uses > 0) then
                @uses -= 1
                return @protection
            else
                return 0
            end
        end

        def discard
            return Dice.discard_element(@uses)
        end

        def to_s
            return "S[#{@protection}, #{@uses}]"
        end
    end
end
