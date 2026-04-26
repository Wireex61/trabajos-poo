package pe.edu.upeu.enums;

public enum EstadoCaso {
    EN_INVESTIGACION("En Investigación"),
    RECUPERADO("Recuperado"),
    CERRADO("Cerrado");

    private final String nombre;

    // Constructor del Enum
    EstadoCaso(String nombre) {
        this.nombre = nombre;
    }

    // Este método es el que JavaFX llama para mostrar el texto en el ComboBox y en la Tabla
    @Override
    public String toString() {
        return nombre;
    }
}