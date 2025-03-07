
#encoding: UTF-8 

require_relative '../Irrgarten/Monster'
require_relative '../Irrgarten/Dice'
 
module Main
  class MainRuby
    def initialize
      
      m1 = Irrgarten::Monster.new("M1", Irrgarten::Dice.random_intelligence, Irrgarten::Dice.random_strength)
      puts m1.to_string
      
      #puts s.to_s
      #puts s.inspect
    end
  end
end

Main::MainRuby.new