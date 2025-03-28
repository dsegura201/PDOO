
#encoding: UTF-8 

require_relative '../Irrgarten/Player'
require_relative '../Irrgarten/Directions'
require_relative '../Irrgarten/Labyrinth'
require_relative '../Irrgarten/Dice'
 
module Main
  class MainRuby
    def initialize
      
      p = Irrgarten::Player.new('1', Irrgarten::Dice.random_intelligence, Irrgarten::Dice.random_strength)
      lab = Irrgarten::Labyrinth.new(5, 5, 2, 2)
      puts lab.to_string
      
      valid_moves = [Irrgarten::Directions::UP, Irrgarten::Directions::DOWN]

      dir = Irrgarten::Directions::UP

      p.move(dir, valid_moves)

      puts "\n"
      puts lab.to_string

    end
  end
end

Main::MainRuby.new