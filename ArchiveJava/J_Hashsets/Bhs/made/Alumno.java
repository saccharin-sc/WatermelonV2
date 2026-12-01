package made;

import java.util.Objects;

public class Alumno {
    private String dni;
    private String nombre;
    private int edad;

    public Alumno(String dni, String nombre, int edad) {
        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return this.nombre;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni, nombre, edad);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        }

        if (!(obj instanceof Alumno)) {
            return false;
        }

        Alumno other = (Alumno)obj;

        return (this.dni == null && other.dni == null) || (this.dni.equals(other.dni));
    }
}
