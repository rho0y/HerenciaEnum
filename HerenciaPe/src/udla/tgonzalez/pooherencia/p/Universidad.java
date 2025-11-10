package udla.tgonzalez.pooherencia.p;

import udla.tgonzalez.pooherencia.p1.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Universidad {
    public static void main(String[] args) {
        /** Creación de Objetos */
        Persona persona1 = new Persona();
        Profesor profesor1= new Profesor();


        // Llamar a la sub clase
        Alumno alumno1 = new Alumno();
        alumno1.setNombre("mini juan");
        alumno1.setGenero(Genero.LGTBIQ);
        System.out.println("Nombre del alumno: " + alumno1.getNombre());
        profesor1.setMateria(Materia.ESTADISTICA);

    }
}