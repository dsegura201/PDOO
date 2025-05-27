
# encoding: UTF-8

module Irrgarten    
    class CombatElement 
        
        def initialize(effect, uses)
            @effect = effect
            @uses = uses
        end

        def discard 
            Dice.discard_element(@uses)
        end 

        def to_s 
            "#{@effect}, #{@uses}"
        end 

        protected 
        def produce_effect
            if @uses > 0
                @uses -= 1
                @effect 
            else
                0
            end
        end

        private_class_method :new
    end
end