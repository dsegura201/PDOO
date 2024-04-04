
#encoding: UTF-8

module Control
  class Controller
    def initialize(game,view)
      @game = game
      @view = view
    end

    def play
      end_of_game = false
      while (!end_of_game)
        @view.show_game(@game.getGameState)
        direction = @view.next_move
        end_of_game = @game.nextStep(direction)
      end
      @view.show_game(@game.getGameState)
      #############################################################################3
      puts "Ha ganado el jugador nº: #{@game.getGameState.getCurrentPlayer}"
    end
  end # class
end # module
