#encoding: UTF-8

require_relative 'Labyrinth'

module Irrgarten
  class TestP1
    def initialize
      labyrinth = Labyrinth.new(5, 5, 3, 1)
      puts labyrinth
    end
  end
end

Irrgarten::TestP1.new
