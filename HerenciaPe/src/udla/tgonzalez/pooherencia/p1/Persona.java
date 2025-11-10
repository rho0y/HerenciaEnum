package udla.tgonzalez.pooherencia.p1;
/**Declaraciòn de Superclase*/

public class Persona {
    /** Atributos de Clase */
    private String nombre;
    private String apellido;
    private int edad;
    private Genero genero;

    /**Constantes*/
    public static final String CORREO="na@dominio.com.ec";

    /** Atributos de Clase */
    public Persona(String nombre, String apellido, int edad, Genero genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.genero = genero;
    }

    public Persona() {
    }

    /** Getters & Setters */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    /** Metodos del programador*/
}
