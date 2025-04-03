class Examen
  @atributo1 = 1
  @atributo2 = 2
  @atributo3 = 3
  @MAX_SUMA_ATRIB = 10
  
  def initialize(param1, param2)
      @atributo1 = param1
      @atributo2 = param2
  
      while(!(cumple_restricciones(param1) && cumple_restricciones(param2)))
      # Código que modifica los atributos
      end
  end
  
  private
  def cumple_restricciones(a)
      result = true
      # Código que modifica el valor de result
      result
  end

  public
  def metodoExamen(e)
    e.cumple_restricciones
     e2= Examen.new(1,2)
    e2.cumple_restricciones(7)
  end
end
 