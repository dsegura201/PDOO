
#encoding: UTF-8

require_relative "CombatElement"

module Irrgarten
    class Weapon < CombatElement
        def initialize(power, uses)
            super(power, uses)
        end

        def attack
            produceEffect
        end

        def to_s
            "W[" + super.to_s + "]"
        end
    end
end
