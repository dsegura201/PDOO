
#encoding: UTF-8 

require_relative '../irrgarten/Game'
require_relative '../irrgarten/UI/TextUI'
require_relative '../irrgarten/controller/Controller'
 
module Main
  class MainRuby
    def initialize
      nplayers = 1
      game = Irrgarten::Game.new(nplayers)
      text_ui = UI::TextUI.new
      controller = Control::Controller.new(game, text_ui)
      controller.play
    end
  end
end

Main::MainRuby.new
