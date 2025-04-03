
#encoding: UTF-8 

require_relative '../Irrgarten/Game'
require_relative '../Irrgarten/Controller/Controller'
require_relative '../Irrgarten/UI/TextUI'
 
module Main
  class MainRuby
    def initialize
      n_players = 1
      game = Irrgarten::Game.new(n_players)
      text_UI = UI::TextUI.new
      controller = Control::Controller.new(game, text_UI)
      controller.play
    end
  end
end

Main::MainRuby.new