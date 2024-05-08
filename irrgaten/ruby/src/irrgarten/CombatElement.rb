
#encoding: UTF-8

module Irrgarten
  class CombatElement
    def initialize(effect, uses)
      @effect = effect
      @uses = uses
    end

    def discard
      Dice.discard_element(@uses)
    end

    def to_string
      "#{@effect}, #{@uses}"
    end

    protected
    def produceEffect
      if @uses > 0
        @uses -=1
        @effect
      else
        0
      end
    end
  end
end
