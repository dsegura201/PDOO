
#encoding: UTF-8

module Irrgarten
  class Shield < CombatElement
    def initialize(power, uses)
      super(power, uses)
    end
  
    def protect
      produceEffect
    end
  
    def to_string
      "S[#{@effect}, #{@uses}]"
    end
  end
end  