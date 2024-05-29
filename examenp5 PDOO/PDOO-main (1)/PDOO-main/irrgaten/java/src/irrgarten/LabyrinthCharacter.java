/**
 * @file LabyrinthCharacter.java
 * @brief Contiene la definición de la clase LabyrinthCharacter.
 */

 package irrgarten;

 /**
  * @brief Clase abstracta que representa un personaje en el laberinto.
  */
 public abstract class LabyrinthCharacter {
   
   private String name; ///< Nombre del personaje.
   private float intelligence; ///< Inteligencia del personaje.
   private float strength; ///< Fuerza del personaje.
   private float health; ///< Salud del personaje.
   private int row; ///< Fila actual del personaje en el laberinto.
   private int col; ///< Columna actual del personaje en el laberinto.
  
   /**
    * @brief Constructor de la clase LabyrinthCharacter.
    * @param name Nombre del personaje.
    * @param intelligence Inteligencia del personaje.
    * @param strength Fuerza del personaje.
    * @param health Salud inicial del personaje.
    */
   public LabyrinthCharacter(String name, float intelligence, float strength, float health) {
     this.name = name;
     this.intelligence = intelligence;
     this.strength = strength;
     this.health = health;
   }
   
   /**
    * @brief Constructor de copia de la clase LabyrinthCharacter.
    * @param other Objeto LabyrinthCharacter del cual copiar los atributos.
    */
   public LabyrinthCharacter(LabyrinthCharacter other) {
     this(other.name, other.intelligence, other.strength, other.health);
     this.row = other.row;
     this.col = other.col;
   }
 
   /**
    * @brief Verifica si el personaje está muerto.
    * @return True si el personaje está muerto, False de lo contrario.
    */
   public boolean dead() {
     return health <= 0;
   }
     
   /**
    * @brief Obtiene la fila actual del personaje en el laberinto.
    * @return La fila actual del personaje.
    */
   public int getRow() {
     return row;
   }
     
   /**
    * @brief Obtiene la columna actual del personaje en el laberinto.
    * @return La columna actual del personaje.
    */
   public int getCol() {
     return col;
   }
     
   /**
    * @brief Obtiene la inteligencia del personaje.
    * @return La inteligencia del personaje.
    */
   protected float getIntelligence() {
     return intelligence;
   }
     
   /**
    * @brief Obtiene la fuerza del personaje.
    * @return La fuerza del personaje.
    */
   protected float getStrength() {
     return strength;
   }
     
   /**
    * @brief Obtiene la salud del personaje.
    * @return La salud del personaje.
    */
   protected float getHealth() {
     return health;
   }
   
   /**
    * @brief Establece la salud del personaje.
    * @param health La salud a establecer.
    */
   protected void setHealth(float health){
     this.health = health;
   }
    
   /**
    * @brief Establece la posición del personaje en el laberinto.
    * @param row Fila en la que se ubicará el personaje.
    * @param col Columna en la que se ubicará el personaje.
    */
   public void setPos(int row, int col){
     this.row = row;
     this.col = col;
   }
  
   /**
    * @brief Convierte el objeto LabyrinthCharacter a una cadena de caracteres.
    * @return Cadena que representa al objeto LabyrinthCharacter.
    */
   @Override
   public String toString(){
     return "nombre: " + name + ", vida: " + health + ", inteligencia: " + intelligence + ", fuerza: " + strength + ", fila: " + row + ", columna: " + col;
   }
   
   /**
    * @brief Método que simula un daño recibido por el personaje.
    */
   protected void gotWounded() {
     health--;
   } 
     
   /**
    * @brief Método abstracto que representa el ataque del personaje.
    * @return El valor del ataque realizado.
    */
   public abstract float attack();
   
   /**
    * @brief Método abstracto que representa la defensa del personaje.
    * @param attack El valor del ataque recibido.
    * @return True si el personaje se defiende correctamente, False de lo contrario.
    */
   public abstract boolean defend(float attack);
 } 