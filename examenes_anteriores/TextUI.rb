
#encoding: UTF-8

require 'io/console'
require_relative '../Directions'

module UI

  class TextUI
    #https://gist.github.com/acook/4190379
    def read_char
      STDIN.echo = false
      STDIN.raw!

      input = STDIN.getc.chr
      if input == "\e"
        input << STDIN.read_nonblock(3) rescue nil
        input << STDIN.read_nonblock(2) rescue nil
      end
    ensure
      STDIN.echo = true
      STDIN.cooked!

      return input
    end

    def initialize 
      @indice = 0
    end

    @@DIRECTIONS = [Irrgarten::Directions::UP, Irrgarten::Directions::UP]
    20.times do
      @@DIRECTIONS << Irrgarten::Directions::LEFT
    end      

    def next_move
      output = @@DIRECTIONS[@indice]
      @indice += 1
      output
    end

    #######################################################
    def show_game(game_state)
      puts "Current Player: "
      puts game_state.current_player
      puts "Players: "
      puts game_state.players
      puts "Monsters: "
      puts game_state.monsters
      puts "Labyrinth:"
      puts game_state.labyrinth
      puts "Log:"
      puts game_state.log
    end
  end
end
