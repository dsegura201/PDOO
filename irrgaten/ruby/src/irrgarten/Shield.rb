
#encoding: UTF-8

module Irrgarten
    class Shield
        def initialize (protection, uses)
            @protection = protection
            @uses = uses
        end

        def protect


        end

        def discard

        end

        def toString
            puts "S[" + @protection + ", " + @uses + "]";
        end
    end
end
