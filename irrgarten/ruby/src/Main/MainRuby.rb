
#encoding: UTF-8 

require_relative '../Irrgarten/Shield'
 
module Main
  class MainRuby
    def initialize
      
      s = Irrgarten::Shield.new(0.5, 2)
      puts s.to_s
      puts s.inspect

    end
  end
end

Main::MainRuby.new