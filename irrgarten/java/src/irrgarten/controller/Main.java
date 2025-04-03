class MiClase {
    // Atributo privado de instancia
    private String atributoPrivado;

    // Constructor para inicializar el atributo
    public MiClase(String valor) {
        this.atributoPrivado = valor;
    }

    // Método público para acceder al atributo privado
    public String obtenerAtributo() {
        return atributoPrivado;
    }

    // Método público para modificar el atributo privado
    public void establecerAtributo(String valor) {
        this.atributoPrivado = valor;
    }
}

public class Main {
    public static void main(String[] args) {
        // Crear una instancia de MiClase
        MiClase obj = new MiClase("Valor inicial");

        // Acceder al atributo privado a través de métodos públicos
        System.out.println(obj.obtenerAtributo());  // Imprime "Valor inicial"
        obj.establecerAtributo("Nuevo valor");
        System.out.println(obj.obtenerAtributo());  // Imprime "Nuevo valor"
    }
}
