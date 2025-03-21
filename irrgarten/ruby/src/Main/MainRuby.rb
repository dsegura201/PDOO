
#encoding: UTF-8 

require_relative '../Irrgarten/Player'
require_relative '../Irrgarten/Dice'
require_relative '../Irrgarten/Labyrinth'
 
module Main
  class MainRuby
    def initialize
      
      p = Irrgarten::Player.new('1', Irrgarten::Dice.random_intelligence, Irrgarten::Dice.random_strength)
      lab = Irrgarten::Labyrinth.new(4, 4, 2, 2)
      
      p.new_weapon
      p.attack
      
      puts p.to_string
      puts p.attack
      puts lab.to_string

      #puts s.to_s
      #puts s.inspect
    end
  end
end

Main::MainRuby.new