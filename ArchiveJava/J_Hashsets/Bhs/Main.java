import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import made.Alumno;

public class Main {
    public static void main(String[] args) {
        Set<Alumno> setDeAlumnos = new HashSet<>(Arrays.asList(new Alumno("123A", "Ana", 20),
                new Alumno("456B", "Pedro", 22),
                new Alumno("123A", "Ana María", 25),
                new Alumno("789C", "Lucía", 19)));

        System.out.println(setDeAlumnos);
    }
}
