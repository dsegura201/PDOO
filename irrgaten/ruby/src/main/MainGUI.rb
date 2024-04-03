
#encoding: UTF-8

require_relative '../irrgarten/Game'
require_relative '../irrgarten/UI/TextUI'
require_relative '../irrgarten/controller/Controller'

module Main
  class MainGUI
    def initialize
      nplayers = 1
      # como estan en modulos separados, module:irrgarten de la
      # clase game y ya el metodo!!!!, a parte del require, es decir,
      # hay que decirle sobre que modulo y sobre que CLASE!!
      # module irrrgarten no es el mismo module que main
      game = Irrgarten::Game.new(nplayers)
      text_ui = UI::TextUI.new
      # aqui lo mismo es otro module llamadao control != irrgarten
      controller = Control::Controller.new(game, text_ui)
      controller.play
    end
  end
end

Main::MainGUI.new
