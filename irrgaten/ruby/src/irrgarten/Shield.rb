
#encoding: UTF-8

module Irrgarten
    class Shield < CombatElement
        def initialize(protection, uses)
            super(protection, uses)
        end

        def protect
            produceEffect
        end

        def to_s
            "S[" + super.to_s + "]"
        end
    end
end
